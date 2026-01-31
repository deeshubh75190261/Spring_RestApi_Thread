package com.springboot.rest.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="FTP_USER_MST")
public class Ftp_user_mst {
	
	@Id
	@Column(name="USER_MST_ID")
	 public Integer user_mst_id ;
	@Column(name="USER_ID")
	 public String user_id ;
	@Column(name="USER_NAME")
	 public String user_name ;
	
	public Ftp_user_mst() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Ftp_user_mst(Integer user_mst_id, String user_id, String user_name) {
		super();
		this.user_mst_id = user_mst_id;
		this.user_id = user_id;
		this.user_name = user_name;
	}

	public Integer getUser_mst_id() {
		return user_mst_id;
	}

	public void setUser_mst_id(Integer user_mst_id) {
		this.user_mst_id = user_mst_id;
	}

	public String getUser_id() {
		return user_id;
	}

	public void setUser_id(String user_id) {
		this.user_id = user_id;
	}

	public String getUser_name() {
		return user_name;
	}

	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	
}
