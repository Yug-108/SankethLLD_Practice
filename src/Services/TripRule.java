package Services;

import java.util.List;
import java.util.Optional;

import Models.Expense;

public interface TripRule {
	public Optional<Voilation> check(List<Expense> expenses);
}
