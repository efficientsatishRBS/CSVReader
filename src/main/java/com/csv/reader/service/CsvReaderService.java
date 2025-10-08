package com.csv.reader.service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.csv.reader.model.Employee;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

@Service
public class CsvReaderService {

	public List<Employee> readCsvFile(String path) {
		List<Employee> employees = new ArrayList<>();

		try (Reader reader = new BufferedReader(new FileReader(path)); CSVReader csvReader = new CSVReader(reader)) {

			String line[];
			boolean isHeader = true;

			while ((line = csvReader.readNext()) != null) {
				if (isHeader) {
					isHeader = false;
					continue;
				}

				Employee employee = new Employee(Long.valueOf(line[0]), line[1], line[2]);
				employees.add(employee);
			}

		} catch (IOException | CsvValidationException | NumberFormatException e) {
			e.printStackTrace();
		}

		return employees;

	}
	
	public List<Employee> readCsv(MultipartFile file) {
		List<Employee> employees = new ArrayList<>();
		
		try(CSVReader csvReader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
			
			String line[];
			boolean isHeader = true;
			
			while ((line = csvReader.readNext()) != null) {
				if (isHeader) {
					isHeader = false;
					continue;
				}
				Employee employee = new Employee(Long.valueOf(line[0]), line[1], line[2]);
				employees.add(employee);
			}
			
		} catch (IOException | CsvValidationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		
		
		
		return employees;
		
	}

}
