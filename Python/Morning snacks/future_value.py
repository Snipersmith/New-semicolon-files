def future_investment(investment_amount, monthly_interestRate, years):
	numberOfMonths = years / 12
	future_investment = investment_amount * (1 + monthly_interestRate)** numberOfMonths
	return future_investment

print(future_investment(investment_amount, monthly_interestRate, years))