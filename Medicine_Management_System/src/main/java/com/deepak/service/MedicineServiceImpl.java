package com.deepak.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.deepak.dao.MedicineDao;
import com.deepak.entity.Medicine;

@Service
public class MedicineServiceImpl implements MedicineService  {
	@Autowired
	MedicineDao mediDao;

	@Override
	public String add(Medicine medi) {
		String status=mediDao.mAdd(medi);
		return status;
	}

	@Override
	public String Search() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String Delete() {
		// TODO Auto-generated method stub
		return null;
	}
}
