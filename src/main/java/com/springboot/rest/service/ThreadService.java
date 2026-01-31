package com.springboot.rest.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Service;

import com.springboot.rest.dao.ThreadDao;
import com.springboot.rest.entity.Ftp_user_mst;

@Service
public class ThreadService {

	@Autowired
	private ThreadPoolTaskExecutor taskExecutor;

	@Autowired
	private ThreadDao threadDao;

	@Async("taskExecutor")
	public void performAsyncTask(int taskId) {

		System.out.println("Async task " + taskId + " is running on thread: " + Thread.currentThread().getName());
	}

	public java.util.List<Ftp_user_mst> getUsers() {

		java.util.List<Ftp_user_mst> users = new ArrayList<Ftp_user_mst>();

		users = threadDao.getUser();

		return users;
	}

}
