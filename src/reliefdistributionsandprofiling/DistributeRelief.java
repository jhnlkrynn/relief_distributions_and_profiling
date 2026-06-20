/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reliefdistributionsandprofiling;
import java.sql.*;
import java.util.HashMap;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JComboBox;
import com.toedter.calendar.JDateChooser;
import java.text.SimpleDateFormat;


/**
 *
 * @author Luke
 */
public class DistributeRelief extends javax.swing.JFrame {
    private HashMap<String, Integer> beneficiaryMap = new HashMap<>();
    private HashMap<String, Integer> reliefItemMap = new HashMap<>();

    /**
     * Creates new form DistributeRelief
     * 
 
     */
   public DistributeRelief() {
        initComponents();
        loadBeneficiaries();
        loadReliefItems();
        loadDistributionHistory();
    }
   
   public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/reliefdonationsystem";
    private static final String USER = "root";  
private static final String PASSWORD = ""; // Empty password (try this first)


    public static Connection connect() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }
}
   
  private void loadBeneficiaries() {
    beneficiaryComboBox.removeAllItems(); // Clear existing items
    beneficiaryComboBox.addItem("Select Beneficiary"); // Optional default item

    String query = "SELECT id, first_name, last_name FROM beneficiaries";

try (Connection conn = DatabaseConnection.connect();  // Use the connect() method from DatabaseConnection
     PreparedStatement stmt = conn.prepareStatement(query);
     ResultSet rs = stmt.executeQuery()) {

    while (rs.next()) {
        int id = rs.getInt("id");
        String firstName = rs.getString("first_name");
        String lastName = rs.getString("last_name");
        String fullName = firstName + " " + lastName; // Concatenate first and last name

        beneficiaryComboBox.addItem(fullName);
        beneficiaryMap.put(fullName, id); // Store ID for later use
    }

} catch (SQLException e) {
    e.printStackTrace();  // Print full error for debugging
    JOptionPane.showMessageDialog(this, "Error loading beneficiaries: " + e.getMessage());
}

}
    
private void loadReliefItems() {
    reliefItemComboBox.removeAllItems(); // Clear existing items
    reliefItemComboBox.addItem("Select Item"); // Optional default item

    String query = "SELECT item_name FROM relief_items UNION SELECT item_name FROM donations";

    try (Connection conn = DatabaseConnection.connect(); // Use DatabaseConnection class
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            reliefItemComboBox.addItem(rs.getString("item_name"));
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error loading items: " + e.getMessage());
    }
}


    private void loadDistributionHistory() {
        try (Connection conn = DatabaseConnection.connect()) {
            if (conn == null) return;

            String query = "SELECT id, beneficiary_id, relief_item, quantity, date_distributed FROM relief_distribution";
            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            DefaultTableModel model = (DefaultTableModel) evacueesTable.getModel();
            model.setRowCount(0);

            while (rs.next()) {
                int id = rs.getInt("id");
                int beneficiaryId = rs.getInt("beneficiary_id");
                String reliefItem = rs.getString("relief_item");
                int quantity = rs.getInt("quantity");
                Date dateDistributed = rs.getDate("date_distributed");

                String beneficiaryName = getBeneficiaryName(beneficiaryId);
                model.addRow(new Object[]{id, beneficiaryName, reliefItem, quantity, dateDistributed});
            }

            rs.close();
            stmt.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error loading distribution history: " + e.getMessage());
        }
    }

    private String getBeneficiaryName(int beneficiaryId) {
        for (String name : beneficiaryMap.keySet()) {
            if (beneficiaryMap.get(name) == beneficiaryId) {
                return name;
            }
        }
        return "Unknown";
    }
private void assignRelief() {
    String selectedBeneficiary = (String) beneficiaryComboBox.getSelectedItem();
    if (selectedBeneficiary == null) {
        JOptionPane.showMessageDialog(this, "Please select a beneficiary.");
        return;
    }

    int beneficiaryId = beneficiaryMap.get(selectedBeneficiary);
    String selectedItem = (String) reliefItemComboBox.getSelectedItem();
    if (selectedItem == null) {
        JOptionPane.showMessageDialog(this, "Please select a relief item.");
        return;
    }

    int quantity;
    try {
        quantity = Integer.parseInt(quantityField.getText());
        if (quantity <= 0) {
            JOptionPane.showMessageDialog(this, "Quantity must be greater than zero.");
            return;
        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Invalid quantity. Enter a number.");
        return;
    }

    java.sql.Date dateDistributed = new java.sql.Date(dateDistributedPicker.getDate().getTime());

    try (Connection conn = DatabaseConnection.connect()) {
        if (conn == null) return;

        // Check available quantity
        String checkQuery = "SELECT quantity FROM relief_items WHERE item_name = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkQuery);
        checkStmt.setString(1, selectedItem);
        ResultSet rs = checkStmt.executeQuery();

        int availableQuantity = 0;
        if (rs.next()) {
            availableQuantity = rs.getInt("quantity");
        }
        rs.close();
        checkStmt.close();
         
        


        String updateQuery = "UPDATE relief_items SET quantity = quantity - ? WHERE item_name = ?";
        PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
        updateStmt.setInt(1, quantity);
        updateStmt.setString(2, selectedItem);
        updateStmt.executeUpdate();
        updateStmt.close();

        // Insert into relief_distribution table
        String insertQuery = "INSERT INTO relief_distribution (beneficiary_id, relief_item, quantity, date_distributed) VALUES (?, ?, ?, ?)";
        PreparedStatement insertStmt = conn.prepareStatement(insertQuery);
        insertStmt.setInt(1, beneficiaryId);
        insertStmt.setString(2, selectedItem);
        insertStmt.setInt(3, quantity);
        insertStmt.setDate(4, dateDistributed);
        insertStmt.executeUpdate();
        insertStmt.close();

        JOptionPane.showMessageDialog(this, "Relief assigned successfully!");
        loadDistributionHistory(); // Refresh table
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error in assigning relief: " + e.getMessage());
    }
}

// Method to handle Delete Distribution button click
private void deleteDistribution() {
    int selectedRow = evacueesTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a distribution to delete.");
        return;
    }

    int distributionId = (int) evacueesTable.getValueAt(selectedRow, 0);
    String reliefItem = (String) evacueesTable.getValueAt(selectedRow, 2);
    int quantity = (int) evacueesTable.getValueAt(selectedRow, 3);

    int confirmation = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this distribution?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
    if (confirmation != JOptionPane.YES_OPTION) {
        return;
    }

    try (Connection conn = DatabaseConnection.connect()) {
        if (conn == null) return;

        // Restore the stock
        String updateQuery = "UPDATE relief_items SET quantity = quantity + ? WHERE item_name = ?";
        PreparedStatement updateStmt = conn.prepareStatement(updateQuery);
        updateStmt.setInt(1, quantity);
        updateStmt.setString(2, reliefItem);
        updateStmt.executeUpdate();
        updateStmt.close();

        // Delete the distribution record
        String deleteQuery = "DELETE FROM relief_distribution WHERE id = ?";
        PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery);
        deleteStmt.setInt(1, distributionId);
        deleteStmt.executeUpdate();
        deleteStmt.close();

        JOptionPane.showMessageDialog(this, "Distribution deleted successfully!");
        loadDistributionHistory(); // Refresh table
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "Error in deleting distribution: " + e.getMessage());
    }
}

// Method to handle Clear button click
private void clearFields() {
    beneficiaryComboBox.setSelectedIndex(0);
    reliefItemComboBox.setSelectedIndex(0);
    quantityField.setText("");
    dateDistributedPicker.setDate(null);
}
    
                   
  

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        beneficiaryLabel = new javax.swing.JLabel();
        beneficiaryComboBox = new javax.swing.JComboBox<>();
        reliefItemLabel = new javax.swing.JLabel();
        reliefItemComboBox = new javax.swing.JComboBox<>();
        quantityLabel = new javax.swing.JLabel();
        quantityField = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        dateDistributedPicker = new com.toedter.calendar.JDateChooser();
        assignButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        evacueesTable = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1473, 653));
        getContentPane().setLayout(null);

        beneficiaryLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        beneficiaryLabel.setText("Beneficiary Name");
        getContentPane().add(beneficiaryLabel);
        beneficiaryLabel.setBounds(740, 140, 160, 22);

        beneficiaryComboBox.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        beneficiaryComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        getContentPane().add(beneficiaryComboBox);
        beneficiaryComboBox.setBounds(900, 140, 520, 28);

        reliefItemLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        reliefItemLabel.setText("Relief Item");
        getContentPane().add(reliefItemLabel);
        reliefItemLabel.setBounds(750, 210, 100, 30);

        reliefItemComboBox.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(reliefItemComboBox);
        reliefItemComboBox.setBounds(900, 210, 520, 28);

        quantityLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        quantityLabel.setText("Quantity");
        getContentPane().add(quantityLabel);
        quantityLabel.setBounds(760, 290, 100, 22);

        quantityField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(quantityField);
        quantityField.setBounds(900, 290, 520, 28);

        jLabel1.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        jLabel1.setText("Date Distributed");
        getContentPane().add(jLabel1);
        jLabel1.setBounds(760, 390, 130, 22);

        dateDistributedPicker.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(dateDistributedPicker);
        dateDistributedPicker.setBounds(910, 390, 530, 30);

        assignButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        assignButton.setText("Assign Relief");
        assignButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignButtonActionPerformed(evt);
            }
        });
        getContentPane().add(assignButton);
        assignButton.setBounds(870, 450, 130, 40);

        deleteButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        deleteButton.setText("Delete Distribution");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(1210, 460, 180, 40);

        clearButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(1250, 520, 150, 40);

        evacueesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Beneficiary Name", "Relief Item", "Quantity", "Date Distributed"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(evacueesTable);
        if (evacueesTable.getColumnModel().getColumnCount() > 0) {
            evacueesTable.getColumnModel().getColumn(0).setResizable(false);
            evacueesTable.getColumnModel().getColumn(1).setResizable(false);
            evacueesTable.getColumnModel().getColumn(2).setResizable(false);
            evacueesTable.getColumnModel().getColumn(3).setResizable(false);
            evacueesTable.getColumnModel().getColumn(4).setResizable(false);
        }

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(20, 120, 650, 440);

        jLabel3.setFont(new java.awt.Font("Footlight MT Light", 0, 48)); // NOI18N
        jLabel3.setText("Distribute Relief");
        getContentPane().add(jLabel3);
        jLabel3.setBounds(30, 50, 500, 60);

        jButton1.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(850, 530, 110, 30);

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/reliefdistributionsandprofiling/Background DRIMS.png"))); // NOI18N
        getContentPane().add(jLabel2);
        jLabel2.setBounds(0, 0, 1500, 710);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
       clearFields();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void assignButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignButtonActionPerformed
assignRelief();                                           




    }//GEN-LAST:event_assignButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
    deleteDistribution();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      DashboardFrame MENU = new DashboardFrame();
        this.hide();
        MENU.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(DistributeRelief.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DistributeRelief.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DistributeRelief.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DistributeRelief.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DistributeRelief().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton assignButton;
    private javax.swing.JComboBox<String> beneficiaryComboBox;
    private javax.swing.JLabel beneficiaryLabel;
    private javax.swing.JButton clearButton;
    private com.toedter.calendar.JDateChooser dateDistributedPicker;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTable evacueesTable;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField quantityField;
    private javax.swing.JLabel quantityLabel;
    private javax.swing.JComboBox<String> reliefItemComboBox;
    private javax.swing.JLabel reliefItemLabel;
    // End of variables declaration//GEN-END:variables
}
