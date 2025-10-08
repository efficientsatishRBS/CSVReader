package com.csv.reader.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.csv.reader.model.Employee;
import com.csv.reader.service.CsvReaderService;

@RestController
@RequestMapping("/api")
public class CsvReaderController {
	
	private final CsvReaderService csvReaderService;
	
	public CsvReaderController(CsvReaderService csvReaderService) {
		this.csvReaderService = csvReaderService;
	}
	
	@GetMapping("/read-csv")
	public ResponseEntity<List<Employee>> readCsv(@RequestParam String path) {
		return ResponseEntity.ok(csvReaderService.readCsvFile(path));
	}
	
	@PostMapping("/upload-csv")
	public ResponseEntity<List<Employee>> uploadCsv(@RequestParam MultipartFile file) {
		return ResponseEntity.ok(csvReaderService.readCsv(file));
		
	}

}
