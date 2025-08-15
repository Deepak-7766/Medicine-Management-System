package com.deepak.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.deepak.entity.Medicine;
import com.deepak.service.MedicineService;

@Controller
public class MedicineController {
	
	@Autowired
	MedicineService mediService;
	
	@GetMapping("/home")
public String showHome() {
		return "index";
	}
	
	@GetMapping("/services")
	public String showServices() {
			return "services";
		}
	
	@GetMapping("/about")
	public String showAbout() {
			return "about";
		}
	
	@GetMapping("/contact")
	public String showContact() {
			return "contact";
		}
	
	@RequestMapping("/addpage")
	public String showAddPage() {
		return "addpage";
	}
	
	@RequestMapping("/add")
	public String add(ModelMap map,@RequestParam String id,@RequestParam String name,@RequestParam String count,@RequestParam String des)
	{
		Medicine medi=new Medicine();
		medi.setmID(Integer.parseInt(id));
		medi.setmName(name);
		medi.setmCount(Integer.parseInt(count));
		medi.setmDescription(des);
		String status=mediService.add(medi);
		return status;		
		
	}
}
