package Services.impl;

import java.util.List;
import java.util.Optional;

import Models.Expense;
import Services.ExpenseRule;
import Services.Voilation;

public class DisallowRule implements ExpenseRule {

	@Override
	public Optional<Voilation> check(Expense expenses) {
		
		// TODO Auto-generated method stub
		return Optional.of(Voilation.of("The Expense with trip id: "+expenses.getTripId()+" and expense id: "+expenses.getExpenseId()+" is not allowed"));
	}

}
