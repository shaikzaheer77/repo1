package com.example.demo.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.DTO.FileDownloadDto1;
import com.example.demo.model.UploadFiles;
import com.example.demo.repository.UploadFilesRepository;

@Service
public class UploadFilesService {
	
	@Autowired
	private   UploadFilesRepository uploadFilesRepository;

    public List<UploadFiles>  getList(Long fromId){
    	
    	  return uploadFilesRepository.findByformId(fromId);
    }

    public UploadFiles saveDocument(MultipartFile file,  String title,Long formId ,String uploadedBy) {
        String fileName = StringUtils.cleanPath(file.getOriginalFilename());
        Path path = Paths.get("/home/server1/Pictures/Screenshots/" + fileName);
        System.out.println("uploads path.."+path.toAbsolutePath());
        try {
        	Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to store file " + fileName, e);
        }
        
        
        UploadFiles uploadFile = new UploadFiles();
   
        uploadFile.setFileName(fileName);
        uploadFile.setTitle(title);
        uploadFile.setFilePath(path.toString());
        uploadFile.setCreatedAt(LocalDateTime.now());
        uploadFile.setUpdatedAt(LocalDateTime.now());
        uploadFile.setUploadedBy(uploadedBy);
        uploadFile.setUploadDate(LocalDate.now()); 
        uploadFile.setFormId(formId);
        return uploadFilesRepository.save(uploadFile);
    }

    public FileDownloadDto1 getFile(Long fileId) throws Exception {
    	
    	UploadFiles uploadFile = uploadFilesRepository.findById(fileId)
                .orElseThrow(() -> new FileNotFoundException("File not found with id: " + fileId));

        Path path = Paths.get(uploadFile.getFilePath());
        
        Resource resource = new UrlResource(path.toUri());

        return new FileDownloadDto1(uploadFile.getFileName(), resource);
    }

    public void deleteform(Long id) {
	uploadFilesRepository.deleteByFormId(id);
}
}
