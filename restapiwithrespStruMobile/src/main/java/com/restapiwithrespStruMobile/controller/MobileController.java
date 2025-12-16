package com.restapiwithrespStruMobile.controller;

import com.restapiwithrespStruMobile.entity.Mobile;
import com.restapiwithrespStruMobile.service.MobileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mobiles")
public class MobileController {

	@Autowired
	private MobileService mobileService;

	@PostMapping
	public ResponseEntity<Mobile> addMobile(@RequestBody Mobile mobile) {
		Mobile savedMobile = mobileService.addMobile(mobile);
		return new ResponseEntity<>(savedMobile, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<Mobile>> getAllMobiles() {
		List<Mobile> mobiles = mobileService.getAllMobiles();
		return new ResponseEntity<>(mobiles, HttpStatus.OK);
	}

	@GetMapping("/{id}")
	public ResponseEntity<Mobile> getMobileById(@PathVariable Long id) {
		Optional<Mobile> mobile = mobileService.getMobileById(id);
		return mobile.map(m -> new ResponseEntity<>(m, HttpStatus.OK))
				.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}

	@PutMapping("/{id}")
	public ResponseEntity<Mobile> updateMobile(@PathVariable Long id, @RequestBody Mobile mobile) {
		Mobile updatedMobile = mobileService.updateMobile(id, mobile);
		if (updatedMobile != null) {
			return new ResponseEntity<>(updatedMobile, HttpStatus.OK);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMobile(@PathVariable Long id) {
		boolean deleted = mobileService.deleteMobile(id);
		if (deleted) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
}
