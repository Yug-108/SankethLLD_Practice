package Services.impl;

import java.util.List;
import java.util.Optional;

import Models.Expense;
import Services.TripRule;
import Services.Voilation;

public class MaxTripAmount implements TripRule {
	
	private int amount;
	
	

	public MaxTripAmount(int amount) {
		super();
		this.amount = amount;
	}



	@Override
	public Optional<Voilation> check(List<Expense> expenses) {
		
		int total=0;
		
		for(Expense ex:expenses) {
			total+=ex.getExpenseUSD();
		}
		
		if(total>this.amount) {
			return Optional.of(Voilation.of("The trip budget is: "+total+" which is greater than: "+amount+" so this trip expense is not allowed"));
		}
		
		return Optional.empty();
	}

}
