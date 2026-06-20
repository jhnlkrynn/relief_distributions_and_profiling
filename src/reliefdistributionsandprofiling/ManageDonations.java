/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reliefdistributionsandprofiling;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Luke
 */
public class ManageDonations extends javax.swing.JFrame {
    Connection con;
    PreparedStatement pst;
    ResultSet rs;

    /**
     * Creates new form ManageDonations
     */
    public ManageDonations() {
       initComponents();
        connect();
        loadDonations();
        donationsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        donationsTable.getSelectionModel().addListSelectionListener(e -> fillFieldsFromTable());
    }
    
     private void connect() {
        try {
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/reliefdonationsystem", "root", "");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadDonations() {
        try {
            DefaultTableModel model = (DefaultTableModel) donationsTable.getModel();
            model.setRowCount(0);
            pst = con.prepareStatement("SELECT * FROM donations");
            rs = pst.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("id"), rs.getString("donor_name"), rs.getString("donation_type"),
                        rs.getString("item_name"), rs.getInt("quantity"), rs.getDate("expiry_date"), rs.getDate("date_donated")});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void fillFieldsFromTable() {
        int row = donationsTable.getSelectedRow();
        if (row == -1) return;
        donorNameField.setText(donationsTable.getValueAt(row, 1).toString());
        donationTypeComboBox.setSelectedItem(donationsTable.getValueAt(row, 2).toString());
        itemNameField.setText(donationsTable.getValueAt(row, 3).toString());
        quantityField.setText(donationsTable.getValueAt(row, 4).toString());
        
        java.util.Date expiryDate = (java.util.Date) donationsTable.getValueAt(row, 5);
        if (expiryDate == null) {
            noExpiryCheckBox.setSelected(true);
            expiryDatePicker.setEnabled(false);
        } else {
            noExpiryCheckBox.setSelected(false);
            expiryDatePicker.setDate(expiryDate);
            expiryDatePicker.setEnabled(true);
        }
        dateDonatedPicker.setDate((java.util.Date) donationsTable.getValueAt(row, 6));
    }
    
    private void addDonation() {
        try {
            String query = "INSERT INTO donations (donor_name, donation_type, item_name, quantity, expiry_date, date_donated) VALUES (?, ?, ?, ?, ?, ?)";
            pst = con.prepareStatement(query);
            pst.setString(1, donorNameField.getText());
            pst.setString(2, donationTypeComboBox.getSelectedItem().toString());
            pst.setString(3, itemNameField.getText());
            pst.setInt(4, Integer.parseInt(quantityField.getText()));
            pst.setDate(5, noExpiryCheckBox.isSelected() ? null : new java.sql.Date(expiryDatePicker.getDate().getTime()));
            pst.setDate(6, new java.sql.Date(dateDonatedPicker.getDate().getTime()));
            pst.executeUpdate();
            loadDonations();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void updateDonation() {
        try {
            int row = donationsTable.getSelectedRow();
            if (row == -1) return;
            int id = (int) donationsTable.getValueAt(row, 0);
            String query = "UPDATE donations SET donor_name=?, donation_type=?, item_name=?, quantity=?, expiry_date=?, date_donated=? WHERE id=?";
            pst = con.prepareStatement(query);
            pst.setString(1, donorNameField.getText());
            pst.setString(2, donationTypeComboBox.getSelectedItem().toString());
            pst.setString(3, itemNameField.getText());
            pst.setInt(4, Integer.parseInt(quantityField.getText()));
            pst.setDate(5, noExpiryCheckBox.isSelected() ? null : new java.sql.Date(expiryDatePicker.getDate().getTime()));
            pst.setDate(6, new java.sql.Date(dateDonatedPicker.getDate().getTime()));
            pst.setInt(7, id);
            pst.executeUpdate();
            loadDonations();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void deleteDonation() {
        try {
            int row = donationsTable.getSelectedRow();
            if (row == -1) return;
            int id = (int) donationsTable.getValueAt(row, 0);
            pst = con.prepareStatement("DELETE FROM donations WHERE id=?");
            pst.setInt(1, id);
            pst.executeUpdate();
            loadDonations();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void clearFields() {
        donorNameField.setText("");
        donationTypeComboBox.setSelectedIndex(0);
        itemNameField.setText("");
        quantityField.setText("");
        expiryDatePicker.setDate(null);
        expiryDatePicker.setEnabled(true);
        noExpiryCheckBox.setSelected(false);
        dateDonatedPicker.setDate(null);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        donorNameLabel = new javax.swing.JLabel();
        donorNameField = new javax.swing.JTextField();
        donationTypeLabel = new javax.swing.JLabel();
        donationTypeComboBox = new javax.swing.JComboBox<>();
        itemNameLabel = new javax.swing.JLabel();
        itemNameField = new javax.swing.JTextField();
        quantityLabel = new javax.swing.JLabel();
        quantityField = new javax.swing.JTextField();
        expiryDateLabel = new javax.swing.JLabel();
        expiryDatePicker = new com.toedter.calendar.JDateChooser();
        noExpiryLabel = new javax.swing.JLabel();
        noExpiryCheckBox = new javax.swing.JCheckBox();
        dateDonatedLabel = new javax.swing.JLabel();
        dateDonatedPicker = new com.toedter.calendar.JDateChooser();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        donationsTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1473, 653));
        getContentPane().setLayout(null);

        donorNameLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        donorNameLabel.setText("Donor Name");
        getContentPane().add(donorNameLabel);
        donorNameLabel.setBounds(860, 150, 130, 22);

        donorNameField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(donorNameField);
        donorNameField.setBounds(1010, 150, 410, 28);

        donationTypeLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        donationTypeLabel.setText("Donation Type");
        getContentPane().add(donationTypeLabel);
        donationTypeLabel.setBounds(860, 200, 120, 30);

        donationTypeComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Food", "Clothing", "Medicine", "Others" }));
        getContentPane().add(donationTypeComboBox);
        donationTypeComboBox.setBounds(1010, 200, 410, 30);

        itemNameLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        itemNameLabel.setText("Item Name");
        getContentPane().add(itemNameLabel);
        itemNameLabel.setBounds(870, 250, 110, 30);

        itemNameField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(itemNameField);
        itemNameField.setBounds(1010, 250, 410, 28);

        quantityLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        quantityLabel.setText("Quantity");
        getContentPane().add(quantityLabel);
        quantityLabel.setBounds(880, 300, 70, 30);

        quantityField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(quantityField);
        quantityField.setBounds(1010, 300, 410, 28);

        expiryDateLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        expiryDateLabel.setText("Expiry Date");
        getContentPane().add(expiryDateLabel);
        expiryDateLabel.setBounds(870, 350, 90, 30);

        expiryDatePicker.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(expiryDatePicker);
        expiryDatePicker.setBounds(1010, 350, 410, 30);

        noExpiryLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        noExpiryLabel.setText("No Expiry Date");
        getContentPane().add(noExpiryLabel);
        noExpiryLabel.setBounds(850, 400, 130, 22);

        noExpiryCheckBox.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        noExpiryCheckBox.setText("Check if not applicable");
        getContentPane().add(noExpiryCheckBox);
        noExpiryCheckBox.setBounds(1120, 400, 210, 26);

        dateDonatedLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        dateDonatedLabel.setText("Date Donated");
        getContentPane().add(dateDonatedLabel);
        dateDonatedLabel.setBounds(850, 440, 120, 30);

        dateDonatedPicker.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(dateDonatedPicker);
        dateDonatedPicker.setBounds(1010, 440, 410, 30);

        addButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        addButton.setText("Add Donation");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(830, 490, 160, 40);

        updateButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        updateButton.setText("Update Donation");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(1050, 490, 170, 40);

        deleteButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        deleteButton.setText("Delete Donation");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(1260, 490, 160, 40);

        clearButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(1270, 570, 150, 40);

        donationsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Donor Name", "Donation Type", "Item Name", "Quantity", "Expiry Date", "Date Donated"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(donationsTable);
        if (donationsTable.getColumnModel().getColumnCount() > 0) {
            donationsTable.getColumnModel().getColumn(0).setResizable(false);
            donationsTable.getColumnModel().getColumn(1).setResizable(false);
            donationsTable.getColumnModel().getColumn(2).setResizable(false);
            donationsTable.getColumnModel().getColumn(3).setResizable(false);
            donationsTable.getColumnModel().getColumn(4).setResizable(false);
            donationsTable.getColumnModel().getColumn(5).setResizable(false);
            donationsTable.getColumnModel().getColumn(6).setResizable(false);
        }

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(30, 140, 760, 390);

        jLabel2.setFont(new java.awt.Font("Footlight MT Light", 0, 48)); // NOI18N
        jLabel2.setText("Manage Donations");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(40, 20, 370, 70);

        jButton1.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(840, 550, 120, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/reliefdistributionsandprofiling/Background DRIMS.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(-3, -4, 1500, 600);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
        addDonation();
    }//GEN-LAST:event_addButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
     updateDonation();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
       deleteDonation();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
       clearFields();
    }//GEN-LAST:event_clearButtonActionPerformed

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
            java.util.logging.Logger.getLogger(ManageDonations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ManageDonations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ManageDonations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ManageDonations.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ManageDonations().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JButton clearButton;
    private javax.swing.JLabel dateDonatedLabel;
    private com.toedter.calendar.JDateChooser dateDonatedPicker;
    private javax.swing.JButton deleteButton;
    private javax.swing.JComboBox<String> donationTypeComboBox;
    private javax.swing.JLabel donationTypeLabel;
    private javax.swing.JTable donationsTable;
    private javax.swing.JTextField donorNameField;
    private javax.swing.JLabel donorNameLabel;
    private javax.swing.JLabel expiryDateLabel;
    private com.toedter.calendar.JDateChooser expiryDatePicker;
    private javax.swing.JTextField itemNameField;
    private javax.swing.JLabel itemNameLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JCheckBox noExpiryCheckBox;
    private javax.swing.JLabel noExpiryLabel;
    private javax.swing.JTextField quantityField;
    private javax.swing.JLabel quantityLabel;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}
