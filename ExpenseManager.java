import java.util.*;
import java.util.stream.Collectors;

public class ExpenseManager {
    private java.util.List<Expense> expenses = new ArrayList<>();

    public void addExpense(Expense e) {
        expenses.add(e);
    }

    public java.util.List<Expense> getExpenses() {
        return expenses;
    }

    public Map<String, Double> getCategoryReport() {
        return expenses.stream().collect(Collectors.groupingBy(
            Expense::getCategory, Collectors.summingDouble(Expense::getAmount)
        ));
    }
}
