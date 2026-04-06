package com.zorvyn.finance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zorvyn.finance.dto.DashboardSummaryDTO;
import com.zorvyn.finance.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	// admins and analysts can see the summary dashboard
	@PreAuthorize("hasAnyRole('ADMIN', 'ANALYST')")
	@GetMapping("/summary")
	public ResponseEntity<DashboardSummaryDTO> getDashboardSummary() {
		return ResponseEntity.ok(dashboardService.getSummary());
	}
}
