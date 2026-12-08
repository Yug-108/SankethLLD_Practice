package Models;

public class Expense {
	
	private String expenseId;
	
	private String tripId;
	
	private ExpenseType expenseType;
	
	private int expenseUSD;

	public String getExpenseId() {
		return expenseId;
	}

	public void setExpenseId(String expenseId) {
		this.expenseId = expenseId;
	}

	public String getTripId() {
		return tripId;
	}

	public void setTripId(String tripId) {
		this.tripId = tripId;
	}

	public ExpenseType getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(ExpenseType expenseType) {
		this.expenseType = expenseType;
	}

	public int getExpenseUSD() {
		return expenseUSD;
	}

	public void setExpenseUSD(int expenseUSD) {
		this.expenseUSD = expenseUSD;
	}

	public Expense(String expenseId, String tripId, ExpenseType expenseType, int expenseUSD) {
		super();
		this.expenseId = expenseId;
		this.tripId = tripId;
		this.expenseType = expenseType;
		this.expenseUSD = expenseUSD;
	}

	public Expense() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
