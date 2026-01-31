package com.springboot.rest.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.springboot.rest.entity.Ftp_user_mst;
import com.springboot.rest.repository.FtpUserRepo;

@Repository
public class ThreadDao {

	@Autowired
	private FtpUserRepo ftpUserRepo;

	public List<Ftp_user_mst> getUser() {

		return this.ftpUserRepo.findAll();
	}

}
