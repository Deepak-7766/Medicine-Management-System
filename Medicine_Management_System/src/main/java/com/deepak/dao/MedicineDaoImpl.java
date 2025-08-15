package com.deepak.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.deepak.entity.Medicine;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class MedicineDaoImpl implements MedicineDao{
	@Autowired
	JdbcTemplate JdbcTemplate;
	
	@Override
	public String mAdd(Medicine medi) {
		Medicine midi=mSearch(medi.getmID());
		if(midi==null)
		{
			int rowCount=JdbcTemplate.update("insert into medicine_table values('"+medi.getmID()+"','"+medi.getmName()+"','"+medi.getmCount()+"','"+medi.getmDescription()+"')");
			if(rowCount==1)
			{
				return "success";
			}else {
				return "existed";
			}
		}else
		{
			return "existed";
		}
	}

	@Override
	public String mDelete(int mid) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Medicine mSearch(int mid) {
		Medicine md;
		List<Medicine> mediList=JdbcTemplate.query("select * from medicine_table where ID='"+mid+"'", (rs,rowCount) -> {
			Medicine m=new Medicine();
			m.setmID(Integer.parseInt(rs.getString("ID")));
			m.setmName(rs.getString("NAME"));
			m.setmCount(Integer.parseInt(rs.getString("COUNT")));
			m.setmDescription(rs.getString("DESCREPTION"));
			return m;
		});
		if(mediList.isEmpty()==true)
		{
			
			md=null;
		}else {
			
			return md=mediList.get(0);
		}
		return md;
	}
}
