package Services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import Models.Expense;
import Models.ExpenseType;
import Services.ExpenseRule;
import Services.RuleEngine;
import Services.TripRule;
import Services.Voilation;

public class SimpleRuleEngine implements RuleEngine{

	@Override
	public List<Voilation> evaluate(List<Expense> expenses, Map<ExpenseType, List<ExpenseRule>> expenseRulesRegistry,
			List<ExpenseRule> expenseRules, List<TripRule> tripRules) {
		List<Voilation> voilation = new ArrayList<>();
		for(Expense ex:expenses) {
			List<ExpenseRule> typeRules =  expenseRulesRegistry.getOrDefault(ex.getExpenseType(), List.of());
			doCheck(ex, typeRules, voilation);
			doCheck(ex, expenseRules, voilation);
		}
		
		for(TripRule trip: tripRules) {
			Optional<Voilation> vo =  trip.check(expenses);
			if(vo.isPresent()) {
				voilation.add(vo.get());
			}
			else {
				voilation.add(Voilation.of("Hi"));
			}
		}
		
		
		return voilation;
	}
	
	public List<Voilation> doCheck(Expense ex,List<ExpenseRule> typeRules,List<Voilation> voilation){
		for(ExpenseRule rule: typeRules) {
			Optional<Voilation> v =  rule.check(ex);
			if(v.isPresent()) {
				voilation.add(v.get());
			}
		}
		return voilation;
		
	}

}
