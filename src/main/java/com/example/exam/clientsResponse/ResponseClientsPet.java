package com.example.exam.clientsResponse;

import java.util.List;

public class ResponseClientsPet {

	private Integer id;
	private ResponseCategory category;
	private String name;
	private List<ResponsePhotoUrls> responsePhotoUrls;
	private List<ResponseTags> tags;
	private String status;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public ResponseCategory getCategory() {
		return category;
	}
	public void setCategory(ResponseCategory category) {
		this.category = category;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<ResponsePhotoUrls> getResponsePhotoUrls() {
		return responsePhotoUrls;
	}
	public void setResponsePhotoUrls(List<ResponsePhotoUrls> responsePhotoUrls) {
		this.responsePhotoUrls = responsePhotoUrls;
	}
	public List<ResponseTags> getTags() {
		return tags;
	}
	public void setTags(List<ResponseTags> tags) {
		this.tags = tags;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}


}
