package Services;

import java.util.List;
import java.util.Optional;
import Models.Expense;

public interface ExpenseRule {
	
	public Optional<Voilation> check(Expense expenses);
	
}
