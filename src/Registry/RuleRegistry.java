package Registry;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Models.ExpenseType;
import Services.ExpenseRule;
import Services.TripRule;
import Services.impl.DisallowRule;
import Services.impl.MaxExpenseAmount;
import Services.impl.MaxTripAmount;

public class RuleRegistry {
	
	public static Map<ExpenseType, List<ExpenseRule>> getExpenseRuleRegistry() {
		
		Map<ExpenseType, List<ExpenseRule>> expenserule = new HashMap<>();
		expenserule.put(ExpenseType.AIRFARE, 
					List.of( new DisallowRule())
				);
		expenserule.put(ExpenseType.RESTAURANT, 
				List.of(new MaxExpenseAmount(75))
				
				);
		return expenserule;
	}
	
	public static List<ExpenseRule> getAllExpenseRules(){
		return List.of(
				new MaxExpenseAmount(200)
				);
	}
	
	public static List<TripRule> getAllTripRules(){
		return List.of(
				new MaxTripAmount(2000)
				);
	}
}
