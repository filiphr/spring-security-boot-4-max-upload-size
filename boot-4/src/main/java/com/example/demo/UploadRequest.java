package com.example.demo;

import org.springframework.web.multipart.MultipartFile;

public class UploadRequest {

	private MultipartFile media;

	private String mediaName;

	public MultipartFile getMedia() {
		return media;
	}

	public void setMedia(MultipartFile media) {
		this.media = media;
	}

	public String getMediaName() {
		return mediaName;
	}

	public void setMediaName(String mediaName) {
		this.mediaName = mediaName;
	}

}
