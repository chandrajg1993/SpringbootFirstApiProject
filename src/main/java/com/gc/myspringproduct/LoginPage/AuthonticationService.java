package com.gc.myspringproduct.LoginPage;

public class AuthonticationService {
	
	public boolean isValidUserAuthonticate(String userName , String userPassword) {
		
		boolean isUserValid = userName.equals("Deep");
		boolean isUserPasswordValid = userPassword.equals("Deep@123") ;
		
		return  isUserValid &&isUserPasswordValid ;
		
	}

}
