package com.example.userAuth.dto;

public class CommonResponseDto <T> {
	
	private static final long serialVersionUID = 1L;

	private T responseData;
	private String statusdescription;
	private String statusCode;
	private String errorCode;
	private String errordescription;
	public T getResponseData() {
		return responseData;
	}
	public void setResponseData(T responseData) {
		this.responseData = responseData;
	}
	public String getStatusdescription() {
		return statusdescription;
	}
	public void setStatusdescription(String statusdescription) {
		this.statusdescription = statusdescription;
	}
	public String getStatusCode() {
		return statusCode;
	}
	public void setStatusCode(String statusCode) {
		this.statusCode = statusCode;
	}
	public String getErrorCode() {
		return errorCode;
	}
	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrordescription() {
		return errordescription;
	}
	public void setErrordescription(String errordescription) {
		this.errordescription = errordescription;
	}
	public static long getSerialversionuid() {
		return serialVersionUID;
	}

}
