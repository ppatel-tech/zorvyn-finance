package com.zorvyn.finance.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.zorvyn.finance.dto.DashboardSummaryDTO;
import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;
import com.zorvyn.finance.repository.FinancialRecordRepository;

@Service
public class DashboardService {

	private final FinancialRecordRepository recordRepository;

	public DashboardService(FinancialRecordRepository recordRepository) {
		this.recordRepository = recordRepository;
	}

	public DashboardSummaryDTO getSummary() {
		DashboardSummaryDTO summary = new DashboardSummaryDTO();

		// total income and expenses
		double totalIncome = recordRepository.sumAmountByType(RecordType.INCOME);
		double totalExpenses = recordRepository.sumAmountByType(RecordType.EXPENSE);

		summary.setTotalIncome(totalIncome);
		summary.setTotalExpenses(totalExpenses);
		summary.setNetBalance(totalIncome - totalExpenses);

		// category-wise breakdown
		List<Object[]> categoryData = recordRepository.findCategoryWiseTotals();
		Map<String, Double> categoryTotals = new LinkedHashMap<>();
		for (Object[] row : categoryData) {
			categoryTotals.put((String) row[0], (Double) row[1]);
		}
		summary.setCategoryWiseTotals(categoryTotals);

		// recent 5 transactions
		List<FinancialRecord> recentRecords = recordRepository.findAllByOrderByDateDesc(PageRequest.of(0, 5));
		List<Map<String, Object>> recentList = new ArrayList<>();
		for (FinancialRecord rec : recentRecords) {
			Map<String, Object> item = new HashMap<>();
			item.put("id", rec.getId());
			item.put("amount", rec.getAmount());
			item.put("type", rec.getType());
			item.put("category", rec.getCategory());
			item.put("date", rec.getDate());
			item.put("notes", rec.getNotes());
			recentList.add(item);
		}
		summary.setRecentTransactions(recentList);

		// monthly trends
		List<Object[]> trends = recordRepository.findMonthlyTrends();
		List<Map<String, Object>> trendList = new ArrayList<>();
		for (Object[] row : trends) {
			Map<String, Object> item = new HashMap<>();
			item.put("year", row[0]);
			item.put("month", row[1]);
			item.put("type", row[2]);
			item.put("total", row[3]);
			trendList.add(item);
		}
		summary.setMonthlyTrends(trendList);

		return summary;
	}
}
