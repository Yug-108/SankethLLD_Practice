package Services.impl;

import java.util.Optional;

import Models.Expense;
import Services.ExpenseRule;
import Services.Voilation;

public class MaxExpenseAmount implements ExpenseRule{
	
	private double amount;
	
	public MaxExpenseAmount(double amount) {
		super();
		this.amount = amount;
	}
	
	

	@Override
	public Optional<Voilation> check(Expense expenses) {
		
		if(expenses.getExpenseUSD() > amount) {
			return Optional.of(Voilation.of("The expense amount: "+expenses.getExpenseUSD()+" is greater than actual limit: "+amount));
		}
		
		return Optional.empty();
	}

}
