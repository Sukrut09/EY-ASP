package SukrutCo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import SukrutCo.Entity.AspirantEntity;
import SukrutCo.Service.AspService;

@RestController
@RequestMapping("/asp")
public class AspController {

	@Autowired
	private AspService service;

	@PostMapping("/save")
	public String save(@RequestBody AspirantEntity asp) {

		return service.saveRecords(asp);

	}

	@GetMapping("/get")
	public AspirantEntity AspById(@RequestBody Integer Aid) {

		return service.getById(Aid);

	}

	@GetMapping("/all")
	public List<AspirantEntity> getAll() {

		return service.fetchAll();

	}

	@GetMapping("/info")
	public String getInfo() {

		return "data from aspirant producer";

	}
}
