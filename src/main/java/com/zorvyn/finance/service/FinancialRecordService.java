package com.zorvyn.finance.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.repository.FinancialRecordRepository;

@Service
public class FinancialRecordService {

	private final FinancialRecordRepository recordRepository;

	public FinancialRecordService(FinancialRecordRepository recordRepository) {
		this.recordRepository = recordRepository;
	}

	// create record
	public FinancialRecord createRecord(FinancialRecord record) {
		return recordRepository.save(record);
	}

	// get all records
	public List<FinancialRecord> getAllRecords() {
		return recordRepository.findAll();
	}

	// get by id
	public FinancialRecord getRecordById(Long id) {
		return recordRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Record not found with id: " + id));
	}

	// update record
	public FinancialRecord updateRecord(Long id, FinancialRecord updatedRecord) {
		FinancialRecord existing = getRecordById(id);

		existing.setAmount(updatedRecord.getAmount());
		existing.setType(updatedRecord.getType());
		existing.setCategory(updatedRecord.getCategory());
		existing.setDate(updatedRecord.getDate());
		existing.setNotes(updatedRecord.getNotes());

		return recordRepository.save(existing);
	}

	// delete record
	public void deleteRecord(Long id) {
		if (!recordRepository.existsById(id)) {
			throw new RuntimeException("Record not found with id: " + id);
		}
		recordRepository.deleteById(id);
	}

	// filter by type
	public List<FinancialRecord> getByType(RecordType type) {
		return recordRepository.findByType(type);
	}

	// filter by category
	public List<FinancialRecord> getByCategory(String category) {
		return recordRepository.findByCategory(category);
	}

	// filter by date range
	public List<FinancialRecord> getByDateRange(LocalDate start, LocalDate end) {
		return recordRepository.findByDateBetween(start, end);
	}
}
