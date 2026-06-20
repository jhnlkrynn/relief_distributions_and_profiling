/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reliefdistributionsandprofiling;
import com.toedter.calendar.JDateChooser;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;


/**
 *
 * @author Luke
 */
public class ManageBeneficiaries extends javax.swing.JFrame {
     private Connection conn;
       private int selectedRow; 

    /**
     * Creates new form ManageBeneficiaries
     */
    public ManageBeneficiaries() {
        initComponents();
        connectDatabase(); 
        loadBeneficiaries();
        addEventListeners();
    
    }
    
    
    
   private void connectDatabase() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/reliefdonationsystem", "root", "");
            System.out.println("Database Connected Successfully");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
     
     private void loadBeneficiaries() {
        DefaultTableModel model = (DefaultTableModel) beneficiaryTable.getModel();
        model.setRowCount(0);

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM beneficiaries");

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("contact_number"),
                    rs.getString("address"),
                    rs.getInt("family_size"),
                    rs.getString("status"),
                    rs.getString("date_registered")
                });
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
 private void addEventListeners() {
        if (dateRegisteredPicker != null) { 
            dateRegisteredPicker.getDateEditor().addPropertyChangeListener("date", evt -> {
                Date selectedDate = dateRegisteredPicker.getDate();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                if (selectedDate != null) {
                    System.out.println("Selected Date: " + sdf.format(selectedDate));
                }
            });
        } else {
            System.out.println("dateRegisteredPicker is NULL. Check initialization.");
        }

        statusComboBox.addActionListener(evt -> {
            String selectedStatus = (String) statusComboBox.getSelectedItem();
            System.out.println("Selected Status: " + selectedStatus);
        });
    }

  public void setDateField() {
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd")
                    .parse(beneficiaryTable.getValueAt(selectedRow, 7).toString());
            dateRegisteredPicker.setDate(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }


  private void addBeneficiary() {
        String sql = "INSERT INTO beneficiaries (first_name, last_name, contact_number, address, family_size, status, date_registered) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, firstNameField.getText());
            pstmt.setString(2, lastNameField.getText());
            pstmt.setString(3, contactField.getText());
            pstmt.setString(4, addressField.getText());
            pstmt.setInt(5, Integer.parseInt(familySizeField.getText()));
            pstmt.setString(6, statusComboBox.getSelectedItem().toString());

            Date date = dateRegisteredPicker.getDate();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            pstmt.setString(7, (date != null) ? sdf.format(date) : null);

            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Beneficiary added successfully");
            loadBeneficiaries();
            clearFields();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    private void updateBeneficiary() {
        int selectedRow = beneficiaryTable.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (int) beneficiaryTable.getValueAt(selectedRow, 0);
            String sql = "UPDATE beneficiaries SET first_name=?, last_name=?, contact_number=?, address=?, family_size=?, status=?, date_registered=? WHERE id=?";
            try {
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, firstNameField.getText());
                pstmt.setString(2, lastNameField.getText());
                pstmt.setString(3, contactField.getText());
                pstmt.setString(4, addressField.getText());
                pstmt.setInt(5, Integer.parseInt(familySizeField.getText()));
                pstmt.setString(6, statusComboBox.getSelectedItem().toString());

                Date date = dateRegisteredPicker.getDate();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                pstmt.setString(7, (date != null) ? sdf.format(date) : null);

                pstmt.setInt(8, id);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Beneficiary updated successfully");
                loadBeneficiaries();
                clearFields();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a beneficiary to update");
        }
    }
     
  private void deleteBeneficiary() {
        int selectedRow = beneficiaryTable.getSelectedRow();
        if (selectedRow >= 0) {
            int id = (int) beneficiaryTable.getValueAt(selectedRow, 0);
            String sql = "DELETE FROM beneficiaries WHERE id=?";
            try {
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Beneficiary deleted successfully");
                loadBeneficiaries();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a beneficiary to delete");
        }
    }

    
    
    
 private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        contactField.setText("");
        addressField.setText("");
        familySizeField.setText("");
        statusComboBox.setSelectedIndex(0);
        dateRegisteredPicker.setDate(null);
    } 

    

  public static void main(String[] args) {
    SwingUtilities.invokeLater(() -> {
        new ManageBeneficiaries().setVisible(true);
    });
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        firstNameLabel = new javax.swing.JLabel();
        lastNameField = new javax.swing.JTextField();
        lastNameLabel = new javax.swing.JLabel();
        firstNameField = new javax.swing.JTextField();
        contactLabel = new javax.swing.JLabel();
        contactField = new javax.swing.JTextField();
        addressLabel = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        familySizeLabel = new javax.swing.JLabel();
        familySizeField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        statusComboBox = new javax.swing.JComboBox<>();
        dateRegisteredLabel = new javax.swing.JLabel();
        addButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        beneficiaryTable = new javax.swing.JTable();
        dateRegisteredPicker = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1473, 653));
        getContentPane().setLayout(null);

        firstNameLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        firstNameLabel.setText("First Name");
        getContentPane().add(firstNameLabel);
        firstNameLabel.setBounds(880, 120, 100, 30);

        lastNameField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(lastNameField);
        lastNameField.setBounds(990, 170, 420, 28);

        lastNameLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        lastNameLabel.setText("Last Name");
        getContentPane().add(lastNameLabel);
        lastNameLabel.setBounds(880, 170, 90, 30);

        firstNameField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(firstNameField);
        firstNameField.setBounds(990, 120, 420, 30);

        contactLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        contactLabel.setText("Contact Number");
        getContentPane().add(contactLabel);
        contactLabel.setBounds(850, 220, 140, 30);

        contactField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(contactField);
        contactField.setBounds(990, 220, 420, 30);

        addressLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        addressLabel.setText("Address");
        getContentPane().add(addressLabel);
        addressLabel.setBounds(890, 270, 80, 30);

        addressField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        addressField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addressFieldActionPerformed(evt);
            }
        });
        getContentPane().add(addressField);
        addressField.setBounds(990, 270, 420, 30);

        familySizeLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        familySizeLabel.setText("Family Size");
        getContentPane().add(familySizeLabel);
        familySizeLabel.setBounds(870, 320, 100, 30);

        familySizeField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(familySizeField);
        familySizeField.setBounds(990, 320, 420, 30);

        statusLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        statusLabel.setText("Status");
        getContentPane().add(statusLabel);
        statusLabel.setBounds(890, 370, 70, 30);

        statusComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Inactive" }));
        statusComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                statusComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(statusComboBox);
        statusComboBox.setBounds(990, 370, 420, 30);

        dateRegisteredLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        dateRegisteredLabel.setText("Date Registered");
        getContentPane().add(dateRegisteredLabel);
        dateRegisteredLabel.setBounds(850, 420, 130, 30);

        addButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        addButton.setText("Add Beneficiary");
        addButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addButtonActionPerformed(evt);
            }
        });
        getContentPane().add(addButton);
        addButton.setBounds(850, 470, 160, 40);

        updateButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        updateButton.setText("Update Beneficiary");
        updateButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateButtonActionPerformed(evt);
            }
        });
        getContentPane().add(updateButton);
        updateButton.setBounds(1020, 470, 180, 40);

        deleteButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        deleteButton.setText("Delete Beneficiary");
        deleteButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteButtonActionPerformed(evt);
            }
        });
        getContentPane().add(deleteButton);
        deleteButton.setBounds(1210, 470, 200, 40);

        clearButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(1290, 550, 130, 40);

        beneficiaryTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID", "First Name", "Last Name", "Contact Number", "Address", "Family Size", "Status", "Date Registered"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        beneficiaryTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                beneficiaryTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(beneficiaryTable);
        if (beneficiaryTable.getColumnModel().getColumnCount() > 0) {
            beneficiaryTable.getColumnModel().getColumn(0).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(1).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(2).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(3).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(4).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(5).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(6).setResizable(false);
            beneficiaryTable.getColumnModel().getColumn(7).setResizable(false);
        }

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(10, 180, 830, 400);

        dateRegisteredPicker.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(dateRegisteredPicker);
        dateRegisteredPicker.setBounds(990, 420, 430, 30);

        jLabel2.setFont(new java.awt.Font("Footlight MT Light", 0, 48)); // NOI18N
        jLabel2.setText("Manage Beneficiaries");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(20, 20, 500, 60);

        jButton1.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(870, 550, 110, 30);

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        getContentPane().add(jTextField1);
        jTextField1.setBounds(10, 130, 670, 30);

        jButton2.setText("Search");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(700, 130, 140, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/reliefdistributionsandprofiling/Background DRIMS.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1430, 660);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addressFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addressFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_addressFieldActionPerformed

    private void addButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addButtonActionPerformed
      addBeneficiary();
    }//GEN-LAST:event_addButtonActionPerformed

    private void updateButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateButtonActionPerformed
       updateBeneficiary();
    }//GEN-LAST:event_updateButtonActionPerformed

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
       deleteBeneficiary();
    }//GEN-LAST:event_deleteButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
        clearFields();
    }//GEN-LAST:event_clearButtonActionPerformed

    private void beneficiaryTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_beneficiaryTableMouseClicked
 int selectedRow = beneficiaryTable.getSelectedRow(); // Get selected row index

    if (selectedRow != -1) { // Ensure a row is selected
        // Retrieve data from the selected row and set them to text fields
       if (selectedRow != -1) { // Ensure a row is selected
        // Retrieve data from the selected row and set them to text fields
       
      

       selectedRow = beneficiaryTable.getSelectedRow();
        if (selectedRow != -1) {
            firstNameField.setText(beneficiaryTable.getValueAt(selectedRow, 1).toString());
            lastNameField.setText(beneficiaryTable.getValueAt(selectedRow, 2).toString());
            contactField.setText(beneficiaryTable.getValueAt(selectedRow, 3).toString());
            addressField.setText(beneficiaryTable.getValueAt(selectedRow, 4).toString());
            familySizeField.setText(beneficiaryTable.getValueAt(selectedRow, 5).toString());
            statusComboBox.setSelectedItem(beneficiaryTable.getValueAt(selectedRow, 6).toString());
            setDateField();
        }
    }

    // Ensure the class closes properly
}
   
    }//GEN-LAST:event_beneficiaryTableMouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
      DashboardFrame MENU = new DashboardFrame();
        this.hide();
        MENU.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
            DefaultTableModel ob = (DefaultTableModel) beneficiaryTable.getModel();
        TableRowSorter <DefaultTableModel> obj = new TableRowSorter<> (ob);
       beneficiaryTable.setRowSorter(obj);

        String searchKeyword = jTextField1.getText().trim();
        if (!searchKeyword.isEmpty()) {
            obj.setRowFilter(RowFilter.regexFilter("(?i)" + searchKeyword));
        } else {
            obj.setRowFilter(null);
        }
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        DefaultTableModel ob = (DefaultTableModel) beneficiaryTable.getModel();
        TableRowSorter <DefaultTableModel> obj = new TableRowSorter<>(ob);
       beneficiaryTable.setRowSorter (obj);
        
        String searchKeyword = jTextField1.getText().trim();
        if (!searchKeyword.isEmpty()) {
            obj.setRowFilter(RowFilter.regexFilter("(?i)" + searchKeyword));
        } else {
            obj.setRowFilter(null);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void statusComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_statusComboBoxActionPerformed

    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addButton;
    private javax.swing.JTextField addressField;
    private javax.swing.JLabel addressLabel;
    private javax.swing.JTable beneficiaryTable;
    private javax.swing.JButton clearButton;
    private javax.swing.JTextField contactField;
    private javax.swing.JLabel contactLabel;
    private javax.swing.JLabel dateRegisteredLabel;
    private com.toedter.calendar.JDateChooser dateRegisteredPicker;
    private javax.swing.JButton deleteButton;
    private javax.swing.JTextField familySizeField;
    private javax.swing.JLabel familySizeLabel;
    private javax.swing.JTextField firstNameField;
    private javax.swing.JLabel firstNameLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField lastNameField;
    private javax.swing.JLabel lastNameLabel;
    private javax.swing.JComboBox<String> statusComboBox;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}
