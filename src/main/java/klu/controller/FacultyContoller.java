package klu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import klu.model.Faculty;
import klu.model.FacultyManager;

@RestController
@RequestMapping("faculty")
public class FacultyContoller {
	
	@Autowired
	FacultyManager FM;
	
	@PostMapping("save")
	public String save(@RequestBody Faculty F)
	{
		try
		{
			return FM.insertData(F);
		}catch (Exception e) {
			return e.getMessage();
		}
	}
	
	@GetMapping("read")
	public List<Faculty> read()throws Exception
	{
		return FM.readData();
	}
}
