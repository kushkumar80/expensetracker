package com.nit.expensetracker.Service;

import com.nit.expensetracker.dto.AiResponse;

public interface AiService {
 
	AiResponse generateInsights(String email);
}
