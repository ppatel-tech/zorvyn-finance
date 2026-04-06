package com.zorvyn.finance.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.service.FinancialRecordService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

	private final FinancialRecordService recordService;

	public FinancialRecordController(FinancialRecordService recordService) {
		this.recordService = recordService;
	}

	// create record - admin only
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<FinancialRecord> createRecord(@Valid @RequestBody FinancialRecord record) {
		FinancialRecord created = recordService.createRecord(record);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	// get all records - all authenticated roles can view
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
	@GetMapping
	public ResponseEntity<List<FinancialRecord>> getAllRecords() {
		return ResponseEntity.ok(recordService.getAllRecords());
	}

	// get record by id
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
	@GetMapping("/{id}")
	public ResponseEntity<FinancialRecord> getRecordById(@PathVariable Long id) {
		return ResponseEntity.ok(recordService.getRecordById(id));
	}

	// update record - admin only
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<FinancialRecord> updateRecord(@PathVariable Long id, @Valid @RequestBody FinancialRecord record) {
		return ResponseEntity.ok(recordService.updateRecord(id, record));
	}

	// delete record - admin only
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteRecord(@PathVariable Long id) {
		recordService.deleteRecord(id);
		return ResponseEntity.noContent().build();
	}

	// filter by type
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
	@GetMapping("/type/{type}")
	public ResponseEntity<List<FinancialRecord>> getByType(@PathVariable RecordType type) {
		return ResponseEntity.ok(recordService.getByType(type));
	}

	// filter by category
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
	@GetMapping("/category/{category}")
	public ResponseEntity<List<FinancialRecord>> getByCategory(@PathVariable String category) {
		return ResponseEntity.ok(recordService.getByCategory(category));
	}

	// filter by date range
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST', 'VIEWER')")
	@GetMapping("/date")
	public ResponseEntity<List<FinancialRecord>> getByDateRange(
			@RequestParam LocalDate start, @RequestParam LocalDate end) {
		return ResponseEntity.ok(recordService.getByDateRange(start, end));
	}
}
