package Services;

import java.util.List;
import java.util.Map;

import Models.Expense;
import Models.ExpenseType;

public interface RuleEngine {
	
	public List<Voilation> evaluate(
				List<Expense> expenses,
				Map<ExpenseType, List<ExpenseRule>> expenseRulesRegistry,
				List<ExpenseRule> expenseRules,
				List<TripRule> tripRules
			);
}
