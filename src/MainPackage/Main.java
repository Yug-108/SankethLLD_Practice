package MainPackage;

import java.util.List;

import Models.Expense;
import Models.ExpenseType;
import Registry.RuleRegistry;
import Services.impl.SimpleRuleEngine;
import Services.RuleEngine;
import Services.Voilation;

public class Main {
	public static void main(String args[]) {
//		RuleRegistry.getExpenseRuleRegistry()
		
		List<Expense> exp = List.of(new Expense("Exp1", "Trip1", ExpenseType.RESTAURANT, 50),
				new Expense("Exp2", "Trip1", ExpenseType.RESTAURANT, 70),
				new Expense("Exp3", "Trip1", ExpenseType.RESTAURANT, 2100)
				);
		
		RuleEngine ruleEngine = new SimpleRuleEngine();
		List<Voilation> voilation = ruleEngine.evaluate(exp, RuleRegistry.getExpenseRuleRegistry(), RuleRegistry.getAllExpenseRules(), RuleRegistry.getAllTripRules());
		for(Voilation v:voilation) {
			System.out.println(v.getMsg());
		}
	}
}
