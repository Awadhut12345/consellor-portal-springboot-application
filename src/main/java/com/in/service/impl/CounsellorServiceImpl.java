package com.in.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.in.entities.Counsellor;
import com.in.repositories.CounselloRepo;
import com.in.service.CounsellorService;

@Service
public class CounsellorServiceImpl implements CounsellorService {

	@Autowired
	private  CounselloRepo counselloRepo;
	
	@Override
	public boolean registerCounsellorService(Counsellor counsellor) {
		counselloRepo.save(counsellor);
		return true;
	}
	
//	@Override
//	public Counsellor loginCounsellorService(LoginRequest request) {
//		return controllerRepo.save(null);
//	}
//
//	@Override
//	public Counsellor loginCounsellorService(String email, String password) {
//		return null;
//	}

//	@Override
//	public DashboardResponseDto getDashboardInfo(Counsellor counsellorId) {
//		return null;
//	}

}
