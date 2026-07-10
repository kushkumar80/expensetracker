package com.nit.expensetracker.Impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.nit.expensetracker.Repository.ExpenseRepository;
import com.nit.expensetracker.Repository.UserRepository;
import com.nit.expensetracker.Service.AiService;
import com.nit.expensetracker.dto.AiResponse;
import com.nit.expensetracker.entity.Expense;
import com.nit.expensetracker.entity.User;
import com.nit.expensetracker.exception.ResourceNotFoundException;
import com.openai.client.OpenAIClient;
import com.openai.models.responses.Response;
import com.openai.models.responses.ResponseCreateParams;
@Service
public class AiServiceImpl implements AiService {
	
	private final UserRepository ussr;
	private final ExpenseRepository exprepo;
	private final OpenAIClient openAiClient;
	
	public AiServiceImpl(UserRepository ussr, ExpenseRepository exprepo, OpenAIClient openAiClient) {
		this.ussr = ussr;
		this.exprepo = exprepo;
		this.openAiClient = openAiClient;
	}


	@Value("${openai.model}")
	private String model;
	
	
	

	@Override
	public AiResponse generateInsights(String email) {
    
		User user= ussr.findByEmail(email).orElseThrow(()->
		 new ResourceNotFoundException("user  not found " ));
		
		List<Expense> expenses = exprepo.findByUser(user);
		
		StringBuilder prompt = new StringBuilder();
		
		prompt.append(""" 
				
				You are an expert financial advisor.

                Analyze the user's expenses and provide:
                
                1. Spending Summary
                2. Highest Spending Category
                3. Saving Tips
                4. Budget Recommendation
                5. Short Financial Advice

                User Expenses:
				
				""");
		
		double total = 0.0;
		
		for (Expense expense : expenses) {
			total += expense.getAmount();
			
			prompt.append("Title :")
			       .append(expense.getTitle())
			       .append("\n");
			
			prompt.append("Category :")
			       .append(expense.getCategory())
			       .append("\n");
			       
			prompt.append("Amount :")
			       .append(expense.getAmount())
			       .append("\n");
			
		   prompt.append("Description :")
		       .append(expense.getDescription())
		       .append("\n");
			       
		}
		
		prompt.append("Total Expenses : Rs")
		       .append(total);
		
		ResponseCreateParams params =
			    ResponseCreateParams.builder()
			        .model("gpt-5")
			        .input(prompt.toString())
			        .build();
		Response response = openAiClient.responses().create(params);

		String aiText = response.output()
		        .stream()
		        .flatMap(item -> item.message().stream())
		        .flatMap(message -> message.content().stream())
		        .flatMap(content -> content.outputText().stream())
		        .map(outputText -> outputText.text()) 
		        .findFirst()
		        .orElse("No response generated");

		return new AiResponse(aiText);
	}

}
