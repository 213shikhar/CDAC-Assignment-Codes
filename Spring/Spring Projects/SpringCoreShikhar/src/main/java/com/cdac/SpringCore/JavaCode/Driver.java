package com.cdac.SpringCore.JavaCode;

// bean class
public class Driver {
	String url;
	String username;
	String password;
	String drivername;
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getDrivername() {
		return drivername;
	}
	public void setDrivername(String drivername) {
		this.drivername = drivername;
	}
	
	public void entry() {
		System.out.println("Entry Method");
	}
	
	public void exit() {
		System.out.println("Exit Method");
	}
	
	@Override
	public String toString() {
		return "Driver [url=" + url + ", username=" + username + ", password=" + password + ", drivername=" + drivername
				+ "]";
	}
}