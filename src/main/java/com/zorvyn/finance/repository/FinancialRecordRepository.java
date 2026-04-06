package com.zorvyn.finance.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.zorvyn.finance.entity.FinancialRecord;
import com.zorvyn.finance.entity.RecordType;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

	List<FinancialRecord> findByType(RecordType type);

	List<FinancialRecord> findByCategory(String category);

	List<FinancialRecord> findByDateBetween(LocalDate startDate, LocalDate endDate);

	// sum of all amounts for a given type (INCOME or EXPENSE)
	@Query("SELECT COALESCE(SUM(r.amount), 0) FROM FinancialRecord r WHERE r.type = :type")
	double sumAmountByType(@Param("type") RecordType type);

	// category-wise totals
	@Query("SELECT r.category, SUM(r.amount) FROM FinancialRecord r GROUP BY r.category")
	List<Object[]> findCategoryWiseTotals();

	// recent records ordered by date desc
	List<FinancialRecord> findAllByOrderByDateDesc(Pageable pageable);

	// monthly trends - returns year, month, type, total
	@Query("SELECT YEAR(r.date), MONTH(r.date), r.type, SUM(r.amount) " +
		   "FROM FinancialRecord r GROUP BY YEAR(r.date), MONTH(r.date), r.type " +
		   "ORDER BY YEAR(r.date) DESC, MONTH(r.date) DESC")
	List<Object[]> findMonthlyTrends();
}
