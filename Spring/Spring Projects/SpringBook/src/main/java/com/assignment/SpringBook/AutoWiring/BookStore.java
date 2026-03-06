package com.assignment.SpringBook.AutoWiring;

public class BookStore {
	int sid;
	String sname;
	
	public BookStore() {
		super();
	}

	public BookStore(int sid, String sname) {
		super();
		this.sid = sid;
		this.sname = sname;
	}

	public int getSid() {
		return sid;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	@Override
	public String toString() {
		return "BookStore [sid=" + sid + ", sname=" + sname + "]";
	}
}
