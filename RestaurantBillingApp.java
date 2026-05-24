
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RestaurantBillingApp extends JFrame implements ActionListener {

    JCheckBox burger, pizza, coffee;
    JTextField burgerQty, pizzaQty, coffeeQty;
    JTextArea receipt;
    JButton billButton;

    public RestaurantBillingApp() {

        setTitle("Restaurant Billing System");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        burger = new JCheckBox("Burger - Rs.120");
        pizza = new JCheckBox("Pizza - Rs.250");
        coffee = new JCheckBox("Coffee - Rs.50");

        burgerQty = new JTextField(5);
        pizzaQty = new JTextField(5);
        coffeeQty = new JTextField(5);

        add(burger);
        add(new JLabel("Qty"));
        add(burgerQty);

        add(pizza);
        add(new JLabel("Qty"));
        add(pizzaQty);

        add(coffee);
        add(new JLabel("Qty"));
        add(coffeeQty);

        billButton = new JButton("Generate Bill");
        billButton.addActionListener(this);
        add(billButton);

        receipt = new JTextArea(20, 40);
        add(new JScrollPane(receipt));

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        double total = 0;
        StringBuilder bill = new StringBuilder();

        bill.append("===== ITEMIZED RECEIPT =====\n\n");

        if (burger.isSelected()) {
            int qty = Integer.parseInt(burgerQty.getText());
            double amount = qty * 120;
            total += amount;
            bill.append("Burger x " + qty + " = Rs." + amount + "\n");
        }

        if (pizza.isSelected()) {
            int qty = Integer.parseInt(pizzaQty.getText());
            double amount = qty * 250;
            total += amount;
            bill.append("Pizza x " + qty + " = Rs." + amount + "\n");
        }

        if (coffee.isSelected()) {
            int qty = Integer.parseInt(coffeeQty.getText());
            double amount = qty * 50;
            total += amount;
            bill.append("Coffee x " + qty + " = Rs." + amount + "\n");
        }

        double gst = total * 0.05;
        double finalTotal = total + gst;

        bill.append("\n----------------------\n");
        bill.append("Subtotal : Rs." + total + "\n");
        bill.append("GST (5%) : Rs." + gst + "\n");
        bill.append("Total Bill : Rs." + finalTotal);

        receipt.setText(bill.toString());
    }

    public static void main(String[] args) {
        new RestaurantBillingApp();
    }
}