package com.zorvyn.finance.dto;

import java.util.List;
import java.util.Map;

/**
 * DTO for the dashboard summary endpoint.
 * Pulls together all the high-level numbers a finance dashboard would need.
 */
public class DashboardSummaryDTO {

	private double totalIncome;
	private double totalExpenses;
	private double netBalance;
	private Map<String, Double> categoryWiseTotals;
	private List<Map<String, Object>> recentTransactions;
	private List<Map<String, Object>> monthlyTrends;

	public DashboardSummaryDTO() {}

	// getters and setters

	public double getTotalIncome() {
		return totalIncome;
	}

	public void setTotalIncome(double totalIncome) {
		this.totalIncome = totalIncome;
	}

	public double getTotalExpenses() {
		return totalExpenses;
	}

	public void setTotalExpenses(double totalExpenses) {
		this.totalExpenses = totalExpenses;
	}

	public double getNetBalance() {
		return netBalance;
	}

	public void setNetBalance(double netBalance) {
		this.netBalance = netBalance;
	}

	public Map<String, Double> getCategoryWiseTotals() {
		return categoryWiseTotals;
	}

	public void setCategoryWiseTotals(Map<String, Double> categoryWiseTotals) {
		this.categoryWiseTotals = categoryWiseTotals;
	}

	public List<Map<String, Object>> getRecentTransactions() {
		return recentTransactions;
	}

	public void setRecentTransactions(List<Map<String, Object>> recentTransactions) {
		this.recentTransactions = recentTransactions;
	}

	public List<Map<String, Object>> getMonthlyTrends() {
		return monthlyTrends;
	}

	public void setMonthlyTrends(List<Map<String, Object>> monthlyTrends) {
		this.monthlyTrends = monthlyTrends;
	}
}
