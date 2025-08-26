package com.BookManagement.BookAuthontication;

public class AuthResponse {
	public String accessToken;

	public AuthResponse(String token) {
		this.accessToken = token;
	}
}
