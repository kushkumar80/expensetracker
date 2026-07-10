package com.nit.expensetracker.Service;

import com.nit.expensetracker.dto.DashboardResponse;

public interface DashboardService {
	
	public DashboardResponse getDashboardData(String email);

}
