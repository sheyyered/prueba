package com.example.exam.clientsResponse;

/**
 * 
 */
public class ResponseClients {

	private Integer	  id;
	private String	  name;
		private ResponseError error;

	public ResponseError getError() {
		return error;
	}

	public void setError(ResponseError error) {
		this.error = error;
	}

	private String		 status;
		  public Integer getId() {
			  return id;
		  }
		  public void setId(Integer id) {
			  this.id = id;
		  }
		  public String getName() {
			  return name;
		  }
		  public void setName(String name) {
			  this.name = name;
		  }
		  public String getStatus() {
			  return status;
		  }
		  public void setStatus(String status) {
			  this.status = status;
		  }

}
