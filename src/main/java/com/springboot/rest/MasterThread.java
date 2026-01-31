package com.springboot.rest;

import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.springboot.rest.entity.Ftp_user_mst;
import com.springboot.rest.service.ThreadService;

public class MasterThread implements Runnable {

	private static final Logger log = LogManager.getLogger(MasterThread.class);

	@Autowired
	private ThreadService threadService;

	String name;

	public MasterThread() {
		super();
	}

	public void getUserData() {
		try {
			List<Ftp_user_mst> users = threadService.getUsers();
			log.info("+++++++++++++++++++++++++++");
			log.info("User list size: " + users.size());
			log.info("+++++++++++++++++++++++++++");
			for (int i = 0; i < 10; i++) {
				Ftp_user_mst user = users.get(i);
				log.info(user.getUser_id() + " " + user.getUser_name());
			}
			log.info("+++++++++++++++++++++++++++");
		} catch (Exception e) {
			log.error(e);
		}
	}

	@Override
	public void run() {
		name = Thread.currentThread().getName();
		log.info("Current Thread Name : " + name);
		while (true) {
			try {
				getUserData();
				log.info("Thread sleep for 1 minute");
				log.info("+++++++++++++++++++++++++++");
				Thread.sleep(1 * 60 * 1000);
			} catch (Exception e) {
				log.error(e);
			}
		}
	}
}
