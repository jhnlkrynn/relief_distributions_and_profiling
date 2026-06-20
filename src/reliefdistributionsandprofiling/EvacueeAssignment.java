/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package reliefdistributionsandprofiling;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;

public class EvacueeAssignment extends javax.swing.JFrame {

    private Connection conn;
    private PreparedStatement pst;
    private ResultSet rs;

    public EvacueeAssignment() {
        initComponents();
        connectDatabase();
         loadEvacueesData();
        populateEvacuationAreas();
        
        evacueesTable.addMouseListener(new java.awt.event.MouseAdapter() {
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        evacueesTableMouseClicked(evt);
    }
});
        
    }

    private void connectDatabase() {
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost/reliefdonationsystem", "root", "");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Connection Failed: " + ex.getMessage());
        }
    }
private void populateEvacuationAreas() {
    evacuationAreaComboBox.removeAllItems(); // Clear previous items
    evacuationAreaComboBox.addItem("Select Evacuation Area"); // Default selection

    try {
        // Use GROUP BY to avoid duplicates
        String sql = "SELECT evacuation_area_name FROM evacuation_data GROUP BY evacuation_area_name";
        pst = conn.prepareStatement(sql);
        rs = pst.executeQuery();

        System.out.println("Fetching Evacuation Areas...");

        boolean dataExists = false;
        
        while (rs.next()) {
            String area = rs.getString("evacuation_area_name").trim(); // Trim to remove spaces
            evacuationAreaComboBox.addItem(area);
            System.out.println("Loaded Evacuation Area: " + area);
            dataExists = true;
        }

        if (!dataExists) {
            System.out.println("No evacuation areas found in database!");
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error loading evacuation areas: " + ex.getMessage());
        ex.printStackTrace();
    }
}

 public DefaultListModel<String> getRooms(String evacuationArea) {
        DefaultListModel<String> roomList = new DefaultListModel<>();
        String sql = "SELECT DISTINCT room_number FROM evacuation_data WHERE evacuation_area_name = ?";
        
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, evacuationArea);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                roomList.addElement(rs.getString("room_number"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error loading rooms: " + e.getMessage());
        }

        return roomList;
    }
 
private void updateCurrentOccupants() {
    // Ensure the combo boxes have selections before proceeding
    if (evacuationAreaComboBox.getSelectedItem() == null || roomComboBox.getSelectedItem() == null) {
        currentOccupantsField.setText(""); // Clear field if no selection
        return;
    }

    String evacuationArea = evacuationAreaComboBox.getSelectedItem().toString();
    String roomNumber = roomComboBox.getSelectedItem().toString();

    String query = "SELECT current_occupants FROM evacuation_data WHERE evacuation_area_name = ? AND room_number = ?";

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/reliefdonationsystem", "root", "");
         PreparedStatement pstmt = conn.prepareStatement(query)) {

        pstmt.setString(1, evacuationArea);
        pstmt.setString(2, roomNumber);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            int currentOccupants = rs.getInt("current_occupants");
            currentOccupantsField.setText(String.valueOf(currentOccupants));
        } else {
            currentOccupantsField.setText("0"); // If no record is found, set to 0
        }

    } catch (SQLException ex) {
        ex.printStackTrace();
        JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage());
    }
}

 
 private void loadEvacueesData() {
    DefaultTableModel model = (DefaultTableModel) evacueesTable.getModel();
    model.setRowCount(0); // Clear existing rows

    String query = "SELECT family_name, number_of_members, evacuation_area_name, " +
                   "room_number, room_capacity, current_occupants FROM evacuation_data";

    try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/reliefdonationsystem", "root", "");
         PreparedStatement pst = con.prepareStatement(query);
         ResultSet rs = pst.executeQuery()) {

        while (rs.next()) {
            String familyName = rs.getString("family_name");
            int numMembers = rs.getInt("number_of_members");
            String evacuationArea = rs.getString("evacuation_area_name");
            String roomNumber = rs.getString("room_number");
            int roomCapacity = rs.getInt("room_capacity");
            int currentOccupants = rs.getInt("current_occupants");

            // Add row to JTable
            model.addRow(new Object[]{familyName, numMembers, evacuationArea, roomNumber, roomCapacity, currentOccupants});
        }

    } catch (SQLException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error loading evacuee data: " + e.getMessage());
    }
}
 
private void loadRooms(String evacuationAreaName) {
    try {
        // Make sure to match the exact column name as shown in your database (room_number)
        String sql = "SELECT DISTINCT room_number FROM evacuation_data WHERE evacuation_area_name = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, evacuationAreaName);
        rs = pst.executeQuery();

        roomComboBox.removeAllItems();
        roomComboBox.addItem("Select Room"); // Add default selection
        
        while (rs.next()) {
            roomComboBox.addItem(rs.getString("room_number"));
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error loading rooms: " + ex.getMessage());
        ex.printStackTrace(); // Add stack trace for debugging
    }
}

private void loadEvacueeTable() {
    try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/reliefdonationsystem", "root", "");
        String query = "SELECT * FROM evacuation_data";
        PreparedStatement pst = con.prepareStatement(query);
        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = (DefaultTableModel) evacueesTable.getModel();
        model.setRowCount(0); // Clear the table before loading new data

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getString("evacuation_area_name"),
                rs.getString("room_number"),
                rs.getInt("room_capacity"),
                rs.getInt("current_occupants"),
                rs.getString("family_name"),
                rs.getInt("number_of_members")
            });
        }

        rs.close();
        pst.close();
        con.close();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error loading table: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

}


private void updateCapacityField(String roomNumber) {
    try {
        // Fetch room capacity from 'evacuation_data', NOT a separate 'rooms' table
        String sql = "SELECT room_capacity FROM evacuation_data WHERE room_number = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, roomNumber);
        rs = pst.executeQuery();

        if (rs.next()) {
            capacityField.setText(String.valueOf(rs.getInt("room_capacity"))); // Ensure 'room_capacity' exists
        } else {
            capacityField.setText("");
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error retrieving capacity: " + ex.getMessage());
    }
}

  



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        evacuationAreaLabel = new javax.swing.JLabel();
        evacuationAreaComboBox = new javax.swing.JComboBox<>();
        roomLabel = new javax.swing.JLabel();
        roomComboBox = new javax.swing.JComboBox<>();
        capacityLabel = new javax.swing.JLabel();
        capacityField = new javax.swing.JTextField();
        currentOccupantsLabel = new javax.swing.JLabel();
        currentOccupantsField = new javax.swing.JTextField();
        familyNameLabel = new javax.swing.JLabel();
        familyNameField = new javax.swing.JTextField();
        numMembersLabel = new javax.swing.JLabel();
        numMembersField = new javax.swing.JTextField();
        assignButton = new javax.swing.JButton();
        clearButton = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        evacueesTable = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jTextField1 = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1473, 653));
        getContentPane().setLayout(null);

        evacuationAreaLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        evacuationAreaLabel.setText("Evacuation Area");
        getContentPane().add(evacuationAreaLabel);
        evacuationAreaLabel.setBounds(850, 130, 190, 22);

        evacuationAreaComboBox.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        evacuationAreaComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        evacuationAreaComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                evacuationAreaComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(evacuationAreaComboBox);
        evacuationAreaComboBox.setBounds(1070, 120, 360, 40);

        roomLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        roomLabel.setText("Select Room");
        getContentPane().add(roomLabel);
        roomLabel.setBounds(850, 180, 130, 22);

        roomComboBox.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        roomComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                roomComboBoxActionPerformed(evt);
            }
        });
        getContentPane().add(roomComboBox);
        roomComboBox.setBounds(1070, 180, 360, 40);

        capacityLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        capacityLabel.setText("Room Capacity");
        getContentPane().add(capacityLabel);
        capacityLabel.setBounds(850, 230, 120, 30);

        capacityField.setEditable(false);
        capacityField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        capacityField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                capacityFieldActionPerformed(evt);
            }
        });
        getContentPane().add(capacityField);
        capacityField.setBounds(1070, 240, 360, 30);

        currentOccupantsLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        currentOccupantsLabel.setText("Current Occupants ");
        getContentPane().add(currentOccupantsLabel);
        currentOccupantsLabel.setBounds(840, 290, 160, 30);

        currentOccupantsField.setEditable(false);
        currentOccupantsField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(currentOccupantsField);
        currentOccupantsField.setBounds(1070, 290, 360, 30);

        familyNameLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        familyNameLabel.setText("Family Name");
        getContentPane().add(familyNameLabel);
        familyNameLabel.setBounds(860, 350, 110, 16);

        familyNameField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        getContentPane().add(familyNameField);
        familyNameField.setBounds(1070, 340, 360, 30);

        numMembersLabel.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        numMembersLabel.setText("Number of Members");
        getContentPane().add(numMembersLabel);
        numMembersLabel.setBounds(840, 390, 170, 30);

        numMembersField.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        numMembersField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                numMembersFieldActionPerformed(evt);
            }
        });
        getContentPane().add(numMembersField);
        numMembersField.setBounds(1070, 390, 360, 30);

        assignButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        assignButton.setText("Assign Evacuee");
        assignButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                assignButtonActionPerformed(evt);
            }
        });
        getContentPane().add(assignButton);
        assignButton.setBounds(1010, 470, 200, 40);

        clearButton.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        clearButton.setText("Clear");
        clearButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clearButtonActionPerformed(evt);
            }
        });
        getContentPane().add(clearButton);
        clearButton.setBounds(1250, 470, 180, 40);

        evacueesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Family Name ", "Number of Members", "Evacuation Area ", "Room Number ", "Room Capacity", "Current Occupants "
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        evacueesTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                evacueesTableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(evacueesTable);
        if (evacueesTable.getColumnModel().getColumnCount() > 0) {
            evacueesTable.getColumnModel().getColumn(0).setResizable(false);
            evacueesTable.getColumnModel().getColumn(1).setResizable(false);
            evacueesTable.getColumnModel().getColumn(2).setResizable(false);
            evacueesTable.getColumnModel().getColumn(3).setResizable(false);
            evacueesTable.getColumnModel().getColumn(4).setResizable(false);
            evacueesTable.getColumnModel().getColumn(5).setResizable(false);
        }

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(10, 170, 770, 350);

        jLabel2.setFont(new java.awt.Font("Footlight MT Light", 0, 48)); // NOI18N
        jLabel2.setText("Evacuee Assignments");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(17, 46, 530, 90);

        jButton1.setFont(new java.awt.Font("Gill Sans MT", 0, 18)); // NOI18N
        jButton1.setText("Back");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1);
        jButton1.setBounds(840, 530, 100, 30);

        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        getContentPane().add(jTextField1);
        jTextField1.setBounds(20, 130, 620, 30);

        jButton2.setText("Search");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2);
        jButton2.setBounds(660, 130, 110, 30);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/reliefdistributionsandprofiling/Background DRIMS.png"))); // NOI18N
        getContentPane().add(jLabel1);
        jLabel1.setBounds(0, 0, 1470, 720);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void capacityFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_capacityFieldActionPerformed
      
    }//GEN-LAST:event_capacityFieldActionPerformed

    private void numMembersFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_numMembersFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_numMembersFieldActionPerformed

    private void roomComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_roomComboBoxActionPerformed
   evacuationAreaComboBox.addActionListener(e -> updateCurrentOccupants());
roomComboBox.addActionListener(e -> updateCurrentOccupants());

    String selectedRoom = (String) roomComboBox.getSelectedItem();
    
    if (selectedRoom == null || selectedRoom.equals("Select Room")) {
        capacityField.setText(""); // Clear the field if no room is selected
        return;
    }
    
    try {
        String sql = "SELECT room_capacity FROM evacuation_data WHERE room_number = ?";
        pst = conn.prepareStatement(sql);
        pst.setString(1, selectedRoom);
        rs = pst.executeQuery();

        if (rs.next()) {
            int roomCapacity = rs.getInt("room_capacity");
            capacityField.setText(String.valueOf(roomCapacity)); // Display capacity in text field
        } else {
            capacityField.setText("N/A"); // If no capacity is found
        }
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Error fetching room capacity: " + ex.getMessage());
        ex.printStackTrace();
       }
    }//GEN-LAST:event_roomComboBoxActionPerformed

    private void evacuationAreaComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_evacuationAreaComboBoxActionPerformed
evacuationAreaComboBox.addActionListener(e -> updateCurrentOccupants());
roomComboBox.addActionListener(e -> updateCurrentOccupants());
                      
        if (evacuationAreaComboBox.getSelectedItem() != null) {
            String selectedArea = evacuationAreaComboBox.getSelectedItem().toString();
            loadRooms(selectedArea);
        }
                         
   
    


    }//GEN-LAST:event_evacuationAreaComboBoxActionPerformed

    private void evacueesTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_evacueesTableMouseClicked
        int selectedRow = evacueesTable.getSelectedRow(); // Get selected row index
        
        if (selectedRow != -1) { // Ensure a row is selected
            // Retrieve data from the selected row
            String familyName = evacueesTable.getValueAt(selectedRow, 0).toString(); 
            String numMembers = evacueesTable.getValueAt(selectedRow, 1).toString();
            String evacuationArea = evacueesTable.getValueAt(selectedRow, 2).toString();
            String roomNumber = evacueesTable.getValueAt(selectedRow, 3).toString();
            String capacity = evacueesTable.getValueAt(selectedRow, 4).toString();
            String currentOccupants = evacueesTable.getValueAt(selectedRow, 5).toString();

            // Set retrieved values to respective fields
            familyNameField.setText(familyName);
            numMembersField.setText(numMembers);
            evacuationAreaComboBox.setSelectedItem(evacuationArea);
            roomComboBox.setSelectedItem(roomNumber);
            capacityField.setText(capacity);
            currentOccupantsField.setText(currentOccupants);
        }
    }//GEN-LAST:event_evacueesTableMouseClicked

    private void assignButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignButtonActionPerformed
       String evacArea = evacuationAreaComboBox.getSelectedItem().toString();
    String room = roomComboBox.getSelectedItem().toString();
    String capacity = capacityField.getText();
    String currentOccupants = currentOccupantsField.getText();
    String familyName = familyNameField.getText();
    String numMembers = numMembersField.getText();

    
    // Ensure all fields are filled
    if (evacArea.isEmpty() || room.isEmpty() || capacity.isEmpty() || 
        familyName.isEmpty() || numMembers.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    int numOccupants = Integer.parseInt(numMembers);
    int currOccupants = Integer.parseInt(currentOccupants);
    int maxCapacity = Integer.parseInt(capacity);

    // Check if room has enough space
    if (currOccupants + numOccupants > maxCapacity) {
        JOptionPane.showMessageDialog(this, "Not enough space in the room!", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    try {
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/reliefdonationsystem", "root", "");
        String query = "UPDATE evacuation_data SET current_occupants = current_occupants + ? WHERE evacuation_area_name = ? AND room_number = ?";
        PreparedStatement pst = con.prepareStatement(query);
        
        pst.setInt(1, numOccupants);
        pst.setString(2, evacArea);
        pst.setString(3, room);

        int updatedRows = pst.executeUpdate();
        
        if (updatedRows > 0) {
            JOptionPane.showMessageDialog(this, "Family assigned successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            currentOccupantsField.setText(String.valueOf(currOccupants + numOccupants)); // Update field
            loadEvacueeTable(); // Refresh table data
        } else {
            JOptionPane.showMessageDialog(this, "Failed to assign family!", "Error", JOptionPane.ERROR_MESSAGE);
        }

        pst.close();
        con.close();
    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); }
    }//GEN-LAST:event_assignButtonActionPerformed

    private void clearButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clearButtonActionPerformed
         // Clearing text fields
    capacityField.setText("");
    currentOccupantsField.setText("");
    familyNameField.setText("");
    numMembersField.setText("");

    // Resetting combo boxes
    evacuationAreaComboBox.setSelectedIndex(0);
    roomComboBox.setSelectedIndex(0);

    System.out.println("Form cleared!");
    }//GEN-LAST:event_clearButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       DashboardFrame MENU = new DashboardFrame();
        this.hide();
        MENU.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
            DefaultTableModel ob = (DefaultTableModel) evacueesTable.getModel();
        TableRowSorter <DefaultTableModel> obj = new TableRowSorter<> (ob);
       evacueesTable.setRowSorter(obj);

        String searchKeyword = jTextField1.getText().trim();
        if (!searchKeyword.isEmpty()) {
            obj.setRowFilter(RowFilter.regexFilter("(?i)" + searchKeyword));
        } else {
            obj.setRowFilter(null);
        }
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
          DefaultTableModel ob = (DefaultTableModel) evacueesTable.getModel();
        TableRowSorter <DefaultTableModel> obj = new TableRowSorter<>(ob);
     evacueesTable.setRowSorter (obj);
        
        String searchKeyword = jTextField1.getText().trim();
        if (!searchKeyword.isEmpty()) {
            obj.setRowFilter(RowFilter.regexFilter("(?i)" + searchKeyword));
        } else {
            obj.setRowFilter(null);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(EvacueeAssignment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EvacueeAssignment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EvacueeAssignment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EvacueeAssignment.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EvacueeAssignment().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton assignButton;
    private javax.swing.JTextField capacityField;
    private javax.swing.JLabel capacityLabel;
    private javax.swing.JButton clearButton;
    private javax.swing.JTextField currentOccupantsField;
    private javax.swing.JLabel currentOccupantsLabel;
    private javax.swing.JComboBox<String> evacuationAreaComboBox;
    private javax.swing.JLabel evacuationAreaLabel;
    private javax.swing.JTable evacueesTable;
    private javax.swing.JTextField familyNameField;
    private javax.swing.JLabel familyNameLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField numMembersField;
    private javax.swing.JLabel numMembersLabel;
    private javax.swing.JComboBox<String> roomComboBox;
    private javax.swing.JLabel roomLabel;
    // End of variables declaration//GEN-END:variables
}
