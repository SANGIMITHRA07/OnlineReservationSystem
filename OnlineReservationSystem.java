import javax.swing.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class OnlineReservationSystem {
    JFrame frame;
    JTextField userField;
    JPasswordField passField;
    String loggedUser = " ";

    // In-memory "database" replacements
    Map<String, String> loginStore = new HashMap<>();       // username -> password
    Map<Integer, Reservation> reservationStore = new HashMap<>(); // pnr -> reservation

    JTextField passengerField, trainField, fromField, toField, dateField;
    JTextField pnrField;

    // Simple data holder that used to be a DB row
    static class Reservation {
        int pnr;
        String username;
        String passengerName;
        String trainName;
        String fromStation;
        String toStation;
        String journeyDate;

        Reservation(int pnr, String username, String passengerName, String trainName,
                    String fromStation, String toStation, String journeyDate) {
            this.pnr = pnr;
            this.username = username;
            this.passengerName = passengerName;
            this.trainName = trainName;
            this.fromStation = fromStation;
            this.toStation = toStation;
            this.journeyDate = journeyDate;
        }
    }

    public OnlineReservationSystem() {
        frame = new JFrame("Online Reservation System");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        loginPage();
        frame.setVisible(true);
    }

    // LOGIN PAGE
    void loginPage() {
        frame.getContentPane().removeAll();

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Login Page");
        title.setBounds(230, 30, 200, 30);

        JLabel user = new JLabel("Username:");
        user.setBounds(150, 120, 100, 30);

        userField = new JTextField();
        userField.setBounds(250, 120, 180, 30);

        JLabel pass = new JLabel("Password:");
        pass.setBounds(150, 170, 100, 30);

        passField = new JPasswordField();
        passField.setBounds(250, 170, 180, 30);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(250, 240, 100, 35);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.setBounds(250, 290, 100, 35);

        loginBtn.addActionListener(e -> loginUser());
        signupBtn.addActionListener(e -> signupUser());

        panel.add(title);
        panel.add(user);
        panel.add(userField);
        panel.add(pass);
        panel.add(passField);
        panel.add(loginBtn);
        panel.add(signupBtn);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    // SIGNUP
    void signupUser() {
        String username = userField.getText();
        String password = String.valueOf(passField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Username and password cannot be empty!");
            return;
        }

        if (loginStore.containsKey(username)) {
            JOptionPane.showMessageDialog(frame, "Username already exists!");
        } else {
            loginStore.put(username, password);
            JOptionPane.showMessageDialog(frame, "Signup Successful! Now Login.");
        }
    }

    // LOGIN FUNCTION
    void loginUser() {
        String username = userField.getText();
        String password = String.valueOf(passField.getPassword());

        if (loginStore.containsKey(username) && loginStore.get(username).equals(password)) {
            loggedUser = username;
            JOptionPane.showMessageDialog(frame, "Login Successful! Welcome " + loggedUser);
            showMainMenu();
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid Username or Password!");
        }
    }

    // MAIN MENU
    void showMainMenu() {
        frame.getContentPane().removeAll();

        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel welcome = new JLabel("Welcome, " + loggedUser);
        welcome.setBounds(150, 50, 300, 30);

        JButton reservationBtn = new JButton("Reservation Form");
        reservationBtn.setBounds(150, 130, 200, 50);

        JButton cancelBtn = new JButton("Cancellation Form");
        cancelBtn.setBounds(150, 210, 200, 50);

        reservationBtn.addActionListener(e -> showReservationForm());
        cancelBtn.addActionListener(e -> showCancellationForm());

        panel.add(welcome);
        panel.add(reservationBtn);
        panel.add(cancelBtn);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    // RESERVATION FORM
    void showReservationForm() {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Reservation Form");
        title.setBounds(200, 30, 250, 30);

        JLabel passengerLabel = new JLabel("Passenger Name:");
        passengerLabel.setBounds(100, 100, 120, 30);

        passengerField = new JTextField();
        passengerField.setBounds(250, 100, 200, 30);

        JLabel trainLabel = new JLabel("Train Name:");
        trainLabel.setBounds(100, 150, 120, 30);

        trainField = new JTextField();
        trainField.setBounds(250, 150, 200, 30);

        JLabel fromLabel = new JLabel("From Station:");
        fromLabel.setBounds(100, 200, 120, 30);

        fromField = new JTextField();
        fromField.setBounds(250, 200, 200, 30);

        JLabel toLabel = new JLabel("To Station:");
        toLabel.setBounds(100, 250, 120, 30);

        toField = new JTextField();
        toField.setBounds(250, 250, 200, 30);

        JLabel dateLabel = new JLabel("Journey Date:");
        dateLabel.setBounds(100, 300, 120, 30);

        dateField = new JTextField();
        dateField.setBounds(250, 300, 200, 30);

        JButton submitBtn = new JButton("Submit Reservation");
        submitBtn.setBounds(200, 370, 180, 40);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(20, 20, 80, 30);

        submitBtn.addActionListener(e -> reserveTicket());
        backBtn.addActionListener(e -> showMainMenu());

        panel.add(title);
        panel.add(passengerLabel);
        panel.add(passengerField);
        panel.add(trainLabel);
        panel.add(trainField);
        panel.add(fromLabel);
        panel.add(fromField);
        panel.add(toLabel);
        panel.add(toField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(submitBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    // PNR GENERATOR
    int generatePNR() {
        Random r = new Random();
        int pnr;
        do {
            pnr = 100000 + r.nextInt(900000);
        } while (reservationStore.containsKey(pnr)); // avoid collisions
        return pnr;
    }

    // RESERVE TICKET
    void reserveTicket() {
        int pnr = generatePNR();

        Reservation res = new Reservation(
                pnr,
                loggedUser,
                passengerField.getText(),
                trainField.getText(),
                fromField.getText(),
                toField.getText(),
                dateField.getText()
        );

        reservationStore.put(pnr, res);

        JOptionPane.showMessageDialog(frame,
                "Ticket Reserved Successfully!\nPNR Number: " + pnr);
    }

    // CANCELLATION FORM
    void showCancellationForm() {
        frame.getContentPane().removeAll();
        JPanel panel = new JPanel();
        panel.setLayout(null);

        JLabel title = new JLabel("Cancellation Form");
        title.setBounds(200, 50, 250, 30);

        JLabel pnrLabel = new JLabel("Enter PNR Number:");
        pnrLabel.setBounds(120, 150, 150, 30);

        pnrField = new JTextField();
        pnrField.setBounds(270, 150, 180, 30);

        JButton fetchBtn = new JButton("Fetch Ticket");
        fetchBtn.setBounds(200, 220, 150, 40);

        JButton backBtn = new JButton("Back");
        backBtn.setBounds(20, 20, 80, 30);

        fetchBtn.addActionListener(e -> fetchTicket());
        backBtn.addActionListener(e -> showMainMenu());

        panel.add(title);
        panel.add(pnrLabel);
        panel.add(pnrField);
        panel.add(fetchBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.revalidate();
        frame.repaint();
    }

    // FETCH TICKET
    void fetchTicket() {
        int pnr;
        try {
            pnr = Integer.parseInt(pnrField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Please enter a valid numeric PNR!");
            return;
        }

        Reservation res = reservationStore.get(pnr);

        if (res != null) {
            String details =
                    "Passenger: " + res.passengerName +
                            "\nTrain: " + res.trainName +
                            "\nFrom: " + res.fromStation +
                            "\nTo: " + res.toStation +
                            "\nDate: " + res.journeyDate;

            int confirm = JOptionPane.showConfirmDialog(frame,
                    details + "\n\nCancel this ticket?",
                    "Confirm Cancellation",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                reservationStore.remove(pnr);
                JOptionPane.showMessageDialog(frame, "Ticket Cancelled Successfully!");
            }

        } else {
            JOptionPane.showMessageDialog(frame, "Invalid PNR Number!");
        }
    }

    public static void main(String[] args) {
        new OnlineReservationSystem();
    }
}