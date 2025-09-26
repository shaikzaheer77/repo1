package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.DTO.FileDownloadDto1;
import com.example.demo.model.UploadFiles;
import com.example.demo.service.UploadFilesService;

@RestController
@CrossOrigin
@RequestMapping("/api/UploadFiles")
public class UploadFilesController {
	
	@Autowired
	private UploadFilesService uploadFilesService;
	
	
	@GetMapping("/{fromId}")
	public List<UploadFiles> getList(@PathVariable("fromId") Long fromId){
		
		return uploadFilesService.getList(fromId);
	}
	
//	   @PostMapping("/upload")
//	    public void uploadFile(@RequestParam("file") MultipartFile file, String title,Long formId) {
//	       
//		   System.out.println(" START == File :"+file+"Title :"+title+"formId :"+formId);
//		   
//		   
//	    	System.out.println("IN upload File :"+formId);
//	    	UploadFiles uploadFile = uploadFilesService.saveDocument(file, title,formId);
//	        		
//	    	
//	    	System.out.println("After upload File");
//	    	
//	    	     
//	    }
	   @PostMapping("/upload")
	   public void uploadFile(
	       @RequestParam("file") MultipartFile file,
	       @RequestParam("title") String title,
	       @RequestParam("formId") Long formId,
	       @RequestParam("uploadedBy") String uploadedBy
	   ) {
	       System.out.println("START == File :" + file + " Title :" + title + " formId :" + formId);
	       UploadFiles uploadFile = uploadFilesService.saveDocument(file, title, formId, uploadedBy);
	       System.out.println("After upload File");
	   }

	   @GetMapping("/download/{fileId}")
	    public ResponseEntity<Resource> downloadFile(@PathVariable("fileId") Long fileId) throws Exception {
	    	System.out.println("Download request for file: "+fileId);
	    	
	        FileDownloadDto1 fileDownloadDto1 = uploadFilesService.getFile(fileId);
	        
	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileDownloadDto1.getFileName() + "\"")
	                .contentType(MediaType.APPLICATION_OCTET_STREAM)
	                .body(fileDownloadDto1.getResource());
	    }
@DeleteMapping("/{id}")
public void deletebyformid( @PathVariable("id")  Long id) {
	uploadFilesService.deleteform(id);
}
}    
	    
//	    @GetMapping("/listImages")
//	    public ResponseEntity<List<String>> listImages() throws Exception {
//	    	List<UploadFiles>  listOfImages = uploadFilesService.getList();
//	    	List<String>  resources = new ArrayList<>();
//
//	    	for( UploadFiles image : listOfImages) {
//	    		
//	        	System.out.println("Download request for file: "+image.getId());
//	            FileDownloadDto1 fileDownloadDto1 = uploadFilesService.getFile(image.getId()); 
//	            
//	           
//	            Resource res = fileDownloadDto1.getResource();
//	            
//	           
//	            
//	            String content = res.getContentAsString(Charset.defaultCharset());
//	           
//	           
//	            String base64Data = "data:image/png;base64," + Base64.encodeBase64String(content.getBytes());
//	            System.out.println("base64Data:"+base64Data);
//	            System.out.println("base64Data getBytes:"+base64Data.getBytes(Charset.forName("UTF-8")));
//	            
//	            System.out.println("getting the file:"+res.getContentAsString(Charset.forName("UTF-8")));
//	            System.out.println("getting the res: "+res.getFilename());
//	            resources.add(base64Data);
//	            
//	            
//	            
//	    	}
//	    	HttpHeaders headers = new HttpHeaders();
//	    	
//	        System.out.println("Before returing");
//	        return new ResponseEntity<>(resources,headers,HttpStatus.OK);
//	    }
//	    
//	    
	    
	     
//	    @GetMapping("/listImages1")
//	    public ResponseEntity<List<byte[]>> listImagess() throws Exception {
//	    	List<UploadFiles>  listOfImages = uploadFilesService.getList();
//	    	List<byte[]>  resources = new ArrayList<>();
//
//	    	for( UploadFiles image : listOfImages) {
//	    		
//	        	System.out.println("Download request for file: "+image.getId());
//	            FileDownloadDto1 fileDownloadDto1 = uploadFilesService.getFile(image.getId()); 
//	            
//	           
//	            Resource res = fileDownloadDto1.getResource();
//	            
//	            System.out.println("getting the file:"+res.getContentAsString(Charset.defaultCharset()));
//	            System.out.println("getting the res: "+res.getFilename());
//	            
//	            resources.add(res.getContentAsByteArray());
//	           // resources.add(base64Data));
//	            
//	            
//	            
//	    	}
//	    	HttpHeaders headers = new HttpHeaders();
//	    	
//	        System.out.println("Before returing");
//	        return new ResponseEntity<>(resources,headers,HttpStatus.OK);
//	    }
//	     
//	    