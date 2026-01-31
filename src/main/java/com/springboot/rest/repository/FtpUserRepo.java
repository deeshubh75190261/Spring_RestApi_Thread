package com.springboot.rest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot.rest.entity.Ftp_user_mst;

@Repository
public interface FtpUserRepo  extends JpaRepository<Ftp_user_mst, Integer>{

}
