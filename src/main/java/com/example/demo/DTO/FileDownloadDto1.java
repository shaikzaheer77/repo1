package com.example.demo.DTO;

import org.springframework.core.io.Resource;

public class FileDownloadDto1 {
	
	 private final String fileName;
	 private final Resource resource;

	public FileDownloadDto1(String fileName, Resource resource) {
		super();
		this.fileName = fileName;
		this.resource = resource;
	}


	public String getFileName() {
		return fileName;
	}


	public Resource getResource() {
		return resource;
	}
}