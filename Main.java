import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main extends JFrame {

    private ExpenseManager manager = new ExpenseManager();
    private FileService fileService = new FileService();
    private DefaultListModel<String> listModel = new DefaultListModel<>();

    public Main() {
        manager.getExpenses().addAll(fileService.load());

        setTitle("Smart Expense Tracker - Swing");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridLayout(4, 2));

        JTextField amountField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField descField = new JTextField();
        JButton addBtn = new JButton("Add Expense");

        form.add(new JLabel("Amount:"));
        form.add(amountField);

        form.add(new JLabel("Category:"));
        form.add(categoryField);

        form.add(new JLabel("Description:"));
        form.add(descField);

        form.add(addBtn);

        add(form, BorderLayout.NORTH);

        JList<String> expenseList = new JList<>(listModel);
        JScrollPane scroll = new JScrollPane(expenseList);
        add(scroll, BorderLayout.CENTER);

        JButton reportBtn = new JButton("Show Category Report");
        add(reportBtn, BorderLayout.SOUTH);

        refreshList();

        addBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String cat = categoryField.getText();
                String desc = descField.getText();

                Expense exp = new Expense(amount, cat, desc);
                manager.addExpense(exp);
                fileService.save(manager.getExpenses());

                amountField.setText("");
                categoryField.setText("");
                descField.setText("");

                refreshList();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!");
            }
        });

        reportBtn.addActionListener(e -> {
            var report = manager.getCategoryReport();
            StringBuilder sb = new StringBuilder("Category Report:\n");
            report.forEach((c, t) -> sb.append(c).append(": ₹").append(t).append("\n"));
            JOptionPane.showMessageDialog(this, sb.toString());
        });

        setVisible(true);
    }

    private void refreshList() {
        listModel.clear();
        for (Expense e : manager.getExpenses()) {
            listModel.addElement(e.toString());
        }
    }

    public static void main(String[] args) {
        new Main();
    }
}
