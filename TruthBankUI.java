import javax.swing.*;
import java.awt.*;

public class TruthBankUI extends JFrame {
    private BankController controller = new BankController();
    private CardLayout cards = new CardLayout();
    private JPanel mainContainer = new JPanel(cards);
    private Account currentAcc;

    public TruthBankUI() {
        setTitle("TruthBank - Advanced System");
        setSize(450, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainContainer.add(createLoginScreen(), "LOGIN");
        mainContainer.add(createRegisterScreen(), "REG");
        
        add(mainContainer);
        setVisible(true);
    }

    private JPanel createLoginScreen() {
        JPanel p = new JPanel(new GridLayout(4, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        JTextField idF = new JTextField();
        JPasswordField pinF = new JPasswordField();
        JButton logB = new JButton("Login");
        JButton goReg = new JButton("Open New Account");

        p.add(new JLabel("Account ID:")); p.add(idF);
        p.add(new JLabel("PIN:")); p.add(pinF);
        p.add(logB); p.add(goReg);

        logB.addActionListener(e -> {
            currentAcc = controller.login(idF.getText(), new String(pinF.getPassword()));
            if (currentAcc != null) {
                mainContainer.add(createDashboard(), "DASH");
                cards.show(mainContainer, "DASH");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid ID or PIN!");
            }
        });
        goReg.addActionListener(e -> cards.show(mainContainer, "REG"));
        return p;
    }

    private JPanel createRegisterScreen() {
        JPanel p = new JPanel(new GridLayout(4, 1, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        JTextField idF = new JTextField();
        JTextField pinF = new JTextField();
        JButton regB = new JButton("Create Account");

        p.add(new JLabel("Desired ID:")); p.add(idF);
        p.add(new JLabel("Set 4-Digit PIN:")); p.add(pinF);
        p.add(regB);

        regB.addActionListener(e -> {
            controller.register(new Account(idF.getText(), pinF.getText(), 0.0));
            JOptionPane.showMessageDialog(this, "Account Created! Please login.");
            cards.show(mainContainer, "LOGIN");
        });
        return p;
    }

    private JPanel createDashboard() {
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel balLabel = new JLabel("Balance: $" + String.format("%.2f", currentAcc.getBalance()), 0);
        balLabel.setFont(new Font("Arial", Font.BOLD, 22));

        JTextField amountInput = new JTextField();
        amountInput.setBorder(BorderFactory.createTitledBorder("Enter Amount"));

        JButton depBtn = new JButton("Deposit");
        JButton witBtn = new JButton("Withdraw");
        JButton logout = new JButton("Logout");

        JPanel actions = new JPanel(new GridLayout(1, 2, 10, 10));
        actions.add(depBtn); actions.add(witBtn);

        JPanel mid = new JPanel(new GridLayout(2, 1, 10, 10));
        mid.add(amountInput); mid.add(actions);

        p.add(balLabel, BorderLayout.NORTH);
        p.add(mid, BorderLayout.CENTER);
        p.add(logout, BorderLayout.SOUTH);

        // DEPOSIT LOGIC
        depBtn.addActionListener(e -> {
            try {
                double val = Double.parseDouble(amountInput.getText());
                currentAcc.deposit(val);
                controller.save(); // Save to file
                balLabel.setText("Balance: $" + String.format("%.2f", currentAcc.getBalance()));
                amountInput.setText("");
                JOptionPane.showMessageDialog(this, "Successfully Deposited!");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Invalid Number!"); }
        });

        // WITHDRAW LOGIC
        witBtn.addActionListener(e -> {
            try {
                double val = Double.parseDouble(amountInput.getText());
                if (currentAcc.withdraw(val)) {
                    controller.save(); // Save to file
                    balLabel.setText("Balance: $" + String.format("%.2f", currentAcc.getBalance()));
                    amountInput.setText("");
                    JOptionPane.showMessageDialog(this, "Successfully Withdrawn!");
                } else {
                    JOptionPane.showMessageDialog(this, "Insufficient Balance!");
                }
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Invalid Number!"); }
        });

        logout.addActionListener(e -> cards.show(mainContainer, "LOGIN"));
        return p;
    }

    public static void main(String[] args) { new TruthBankUI(); }
}