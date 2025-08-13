import javax.swing.table.DefaultTableModel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.sql.*;

public class MainMenu {
    private static final String DB_URL = "jdbc:sqlite:zoo_management.db";
   

    public static void main(String[] args) {
         try
    {
        for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
            if ("Nimbus".equals(info.getName())) {
                UIManager.setLookAndFeel(info.getClassName());
                break;
            }
        }
    } catch(Exception e) {
        System.out.println("Nimbus not available. Using default look.");
    }
        JFrame frame = new JFrame("Zoo Management System");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 1, 10, 10));

        JButton viewAnimalsBtn = new JButton("View Animals");
        JButton viewFeedingBtn = new JButton("View Feeding Logs");
        JButton viewMedicalBtn = new JButton("View Medical Records");
        JButton addAnimalBtn = new JButton("Add New Animal");
        JButton addMedicalBtn = new JButton("Add Medical Record");
         JButton addVisitorBtn = new JButton("Add Visitor Ticket");
         JButton addFeedingBtn = new JButton("Add Feeding Log"); // MISSING!
         JButton exitBtn = new JButton("Exit");
      

        viewAnimalsBtn.addActionListener(e -> showTableData("SELECT * FROM Animals", "Animals"));
        viewFeedingBtn.addActionListener(e -> showTableData("SELECT * FROM Feeding_Schedule", "Feeding Logs"));
        viewMedicalBtn.addActionListener(e -> showTableData("SELECT * FROM Medical_Records", "Medical Records"));
        addAnimalBtn.addActionListener(e -> openAddAnimalForm());
        addMedicalBtn.addActionListener(e -> openAddMedicalRecordForm());
        addFeedingBtn.addActionListener(e -> openAddFeedingLogForm());
        addVisitorBtn.addActionListener(e -> openAddVisitorTicketForm());
        exitBtn.addActionListener(e -> System.exit(0));

        frame.add(viewAnimalsBtn);
        frame.add(viewFeedingBtn);
        frame.add(viewMedicalBtn);
        frame.add(addMedicalBtn);
        frame.add(addFeedingBtn);
        frame.add(addVisitorBtn);
        frame.add(exitBtn);
        frame.add(addAnimalBtn);
        frame.setLocationRelativeTo(null);
        // Apply style to all buttons
JButton[] buttons = { viewAnimalsBtn, viewFeedingBtn, viewMedicalBtn, exitBtn };
for (JButton btn : buttons) {
    btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btn.setBackground(new Color(173, 216, 230));
    btn.setForeground(Color.BLACK);
}
        frame.setVisible(true);
    }

    private static void showTableData(String query, String title) {
        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnCount = meta.getColumnCount();

            String[] columnNames = new String[columnCount];
            for (int i = 0; i < columnCount; i++) {
                columnNames[i] = meta.getColumnName(i + 1);
            }

            DefaultTableModel model = new DefaultTableModel(columnNames, 0);
            while (rs.next()) {
                Object[] row = new Object[columnCount];
                for (int i = 0; i < columnCount; i++) {
                    row[i] = rs.getObject(i + 1);
                }
                model.addRow(row);
            }

            JTable table = new JTable(model);
            JScrollPane scrollPane = new JScrollPane(table);
            JFrame tableFrame = new JFrame(title);
            tableFrame.add(scrollPane);
            tableFrame.setSize(600, 300);
            tableFrame.setLocationRelativeTo(null);
            tableFrame.setVisible(true);

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    private static void openAddMedicalRecordForm() {
    JFrame formFrame = new JFrame("Add Medical Record");
    formFrame.setSize(400, 400);
    formFrame.setLayout(new GridLayout(7, 2, 10, 10));

    JTextField animalIdField = new JTextField();
    JTextField dateField = new JTextField("YYYY-MM-DD");
    JTextField diagnosisField = new JTextField();
    JTextField treatmentField = new JTextField();
    JTextField vetNameField = new JTextField();

    formFrame.add(new JLabel("Animal ID:"));
    formFrame.add(animalIdField);
    formFrame.add(new JLabel("Date (YYYY-MM-DD):"));
    formFrame.add(dateField);
    formFrame.add(new JLabel("Diagnosis:"));
    formFrame.add(diagnosisField);
    formFrame.add(new JLabel("Treatment:"));
    formFrame.add(treatmentField);
    formFrame.add(new JLabel("Vet Name:"));
    formFrame.add(vetNameField);

    JButton submitBtn = new JButton("Submit");
    formFrame.add(submitBtn);

    submitBtn.addActionListener(e -> {
        String animalIdText = animalIdField.getText().trim();
        String date = dateField.getText().trim();
        String diagnosis = diagnosisField.getText().trim();
        String treatment = treatmentField.getText().trim();
        String vetName = vetNameField.getText().trim();

        if (animalIdText.isEmpty() || date.isEmpty() || diagnosis.isEmpty() || treatment.isEmpty() || vetName.isEmpty()) {
            JOptionPane.showMessageDialog(formFrame, "Please fill all fields.");
            return;
        }

        int animalId;
        try {
            animalId = Integer.parseInt(animalIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(formFrame, "Animal ID must be a valid number.");
            return;
        }

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(
                 "INSERT INTO Medical_Records (animal_id, date, diagnosis, treatment, vet_name) VALUES (?, ?, ?, ?, ?)")) {

            stmt.setInt(1, animalId);
            stmt.setString(2, date);
            stmt.setString(3, diagnosis);
            stmt.setString(4, treatment);
            stmt.setString(5, vetName);

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(formFrame, "Medical record added successfully!");
            formFrame.dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formFrame, "Error: " + ex.getMessage());
        }
    });

    formFrame.setLocationRelativeTo(null);
    formFrame.setVisible(true);
}

    private static void openAddAnimalForm() {
    JFrame formFrame = new JFrame("Add New Animal");
    formFrame.setSize(400, 300);
    formFrame.setLayout(new GridLayout(6, 2, 10, 10));
    formFrame.setLocationRelativeTo(null);

    JTextField nameField = new JTextField();
    JTextField ageField = new JTextField();
    JTextField genderField = new JTextField();
    JTextField speciesIdField = new JTextField();
    JTextField enclosureField = new JTextField();

    formFrame.add(new JLabel("Name:"));
    formFrame.add(nameField);
    formFrame.add(new JLabel("Age:"));
    formFrame.add(ageField);
    formFrame.add(new JLabel("Gender:"));
    formFrame.add(genderField);
    formFrame.add(new JLabel("Species ID:"));
    formFrame.add(speciesIdField);
    formFrame.add(new JLabel("Enclosure:"));
    formFrame.add(enclosureField);

    JButton submitBtn = new JButton("Submit");
    formFrame.add(submitBtn);

    submitBtn.addActionListener(e -> {
         String name = nameField.getText().trim();
    String ageText = ageField.getText().trim();
    String gender = genderField.getText().trim();
    String speciesIdText = speciesIdField.getText().trim();
    String enclosure = enclosureField.getText().trim();

    // Validation
    if (name.isEmpty() || ageText.isEmpty() || gender.isEmpty() || speciesIdText.isEmpty() || enclosure.isEmpty()) {
        JOptionPane.showMessageDialog(formFrame, "Please fill all fields.");
        return;
    }

    int age, speciesId;
    try {
        age = Integer.parseInt(ageText);
        speciesId = Integer.parseInt(speciesIdText);
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(formFrame, "Age and Species ID must be valid numbers.");
        return;
    }

    if (!gender.equalsIgnoreCase("Male") && !gender.equalsIgnoreCase("Female")) {
        JOptionPane.showMessageDialog(formFrame, "Gender must be 'Male' or 'Female'.");
        return;
    }
        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO Animals (name, age, gender, species_id, enclosure) VALUES (?, ?, ?, ?, ?)")) {

            stmt.setString(1, nameField.getText());
            stmt.setInt(2, Integer.parseInt(ageField.getText()));
            stmt.setString(3, genderField.getText());
            stmt.setInt(4, Integer.parseInt(speciesIdField.getText()));
            stmt.setString(5, enclosureField.getText());

            stmt.executeUpdate();
            JOptionPane.showMessageDialog(formFrame, "Animal added successfully!");
            formFrame.dispose();

        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formFrame, "Error: " + ex.getMessage());
        }
    });

    formFrame.setVisible(true);
}

private static void openAddFeedingLogForm() {
    JFrame formFrame = new JFrame("Add Feeding Log");
    formFrame.setSize(400, 350);
    formFrame.setLayout(new GridLayout(6, 2, 10, 10));

    JTextField animalIdField = new JTextField();
    JTextField keeperIdField = new JTextField();
    JTextField dateTimeField = new JTextField("YYYY-MM-DD HH:MM");
    JTextField foodField = new JTextField();

    formFrame.add(new JLabel("Animal ID:"));
    formFrame.add(animalIdField);
    formFrame.add(new JLabel("Zookeeper ID:"));
    formFrame.add(keeperIdField);
    formFrame.add(new JLabel("Date & Time:"));
    formFrame.add(dateTimeField);
    formFrame.add(new JLabel("Food:"));
    formFrame.add(foodField);

    JButton submitBtn = new JButton("Submit");
    formFrame.add(submitBtn);

    submitBtn.addActionListener(e -> {
        String animalIdText = animalIdField.getText().trim();
        String keeperIdText = keeperIdField.getText().trim();
        String dateTime = dateTimeField.getText().trim();
        String food = foodField.getText().trim();

        if (animalIdText.isEmpty() || keeperIdText.isEmpty() || dateTime.isEmpty() || food.isEmpty()) {
            JOptionPane.showMessageDialog(formFrame, "Please fill all fields.");
            return;
        }

        try {
            int animalId = Integer.parseInt(animalIdText);
            int keeperId = Integer.parseInt(keeperIdText);

            try (Connection conn = DriverManager.getConnection(DB_URL);
                 PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO Feeding_Schedule (animal_id, keeper_id, feed_time, food) VALUES (?, ?, ?, ?)")) {

                stmt.setInt(1, animalId);
                stmt.setInt(2, keeperId);
                stmt.setString(3, dateTime);
                stmt.setString(4, food);

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(formFrame, "Feeding log added successfully!");
                formFrame.dispose();

            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(formFrame, "Animal ID and Keeper ID must be valid numbers.");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formFrame, "Error: " + ex.getMessage());
        }
    });

    formFrame.setLocationRelativeTo(null);
    formFrame.setVisible(true);
}

private static void openAddVisitorTicketForm() {
    JFrame formFrame = new JFrame("Add Visitor Ticket");
    formFrame.setSize(400, 350);
    formFrame.setLayout(new GridLayout(6, 2, 10, 10));

    JTextField nameField = new JTextField();
    JTextField visitDateField = new JTextField("YYYY-MM-DD");
    JTextField peopleCountField = new JTextField();
    JTextField priceField = new JTextField();

    formFrame.add(new JLabel("Visitor Name:"));
    formFrame.add(nameField);
    formFrame.add(new JLabel("Visit Date:"));
    formFrame.add(visitDateField);
    formFrame.add(new JLabel("Number of People:"));
    formFrame.add(peopleCountField);
    formFrame.add(new JLabel("Total Price:"));
    formFrame.add(priceField);

    JButton submitBtn = new JButton("Submit");
    formFrame.add(submitBtn);

    submitBtn.addActionListener(e -> {
        String name = nameField.getText().trim();
        String date = visitDateField.getText().trim();
        String peopleText = peopleCountField.getText().trim();
        String priceText = priceField.getText().trim();

        if (name.isEmpty() || date.isEmpty() || peopleText.isEmpty() || priceText.isEmpty()) {
            JOptionPane.showMessageDialog(formFrame, "Please fill all fields.");
            return;
        }

        try {
            int peopleCount = Integer.parseInt(peopleText);
            double price = Double.parseDouble(priceText);

            try (Connection conn = DriverManager.getConnection(DB_URL);
                 PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO Visitor_Tickets (visitor_name, visit_date, num_people, total_price) VALUES (?, ?, ?, ?)")) {

                stmt.setString(1, name);
                stmt.setString(2, date);
                stmt.setInt(3, peopleCount);
                stmt.setDouble(4, price);

                stmt.executeUpdate();
                JOptionPane.showMessageDialog(formFrame, "Visitor ticket added successfully!");
                formFrame.dispose();

            }

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(formFrame, "Number of people and price must be valid numbers.");
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(formFrame, "Error: " + ex.getMessage());
        }
    });

    formFrame.setLocationRelativeTo(null);
    formFrame.setVisible(true);
}

}
