package com.estore.response;

<<<<<<< HEAD

public class ApiResponse {

    private String message;
    private boolean status;

    public ApiResponse() {

    }

    public ApiResponse(String message, boolean status) {
        this.message = message;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
=======
public class ApiResponse {
	private String message;
	private boolean status;
	
	public ApiResponse(String message, boolean status) {
		
		this.message = message;
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}
	
	
>>>>>>> branch 'common_branch' of https://github.com/riddhi-lakde/E-Store_.git
}
