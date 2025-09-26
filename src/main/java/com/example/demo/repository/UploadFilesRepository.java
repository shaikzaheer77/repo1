package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.UploadFiles;

@Repository
public interface UploadFilesRepository  extends JpaRepository<UploadFiles, Long>{
	
	UploadFiles  findByid (Long id);
	
	List<UploadFiles> findByformId (Long fromId);
	void deleteByFormId(Long formId);

}