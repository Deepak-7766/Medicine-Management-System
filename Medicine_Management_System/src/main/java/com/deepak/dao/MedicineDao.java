package com.deepak.dao;

import com.deepak.entity.Medicine;

public interface MedicineDao {
	
	public String mAdd(Medicine medi);
	public String mDelete(int mid);
	public Medicine mSearch(int mid);
}
