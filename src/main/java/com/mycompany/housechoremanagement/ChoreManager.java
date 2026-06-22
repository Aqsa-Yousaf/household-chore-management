
package com.mycompany.housechoremanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Aqsa Yousaf
 */
public class ChoreManager extends javax.swing.JFrame {
    private DBConnection dbConnection;
       private Map<String, Integer> familyMemberMap = new HashMap<>();

    public ChoreManager() {
        initComponents();
        connectDatabase();
        loadChores();
        populateStatusComboBox();
          populateFamilyMembers();
    }
    
      private void populateFamilyMembers() {
        String sql = "SELECT MemberId, MemberName FROM FamilyMembers";
        
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                int memberId = rs.getInt("MemberId");
                String memberName = rs.getString("MemberName");
                familyMemberMap.put(memberName, memberId);
                jComboBoxfamilyMembers.addItem(memberName);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
   

    private void connectDatabase() {
        try {
            Connection conn = DBConnection.getConnection();
            if (conn != null) {
                System.out.println("Connected to database");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Database error: " + e.getMessage(), "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
       private void loadChores() {
        DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
        model.setRowCount(0); // Clear table
        String sql =  "SELECT c.ChoreId,c.ChoreName, c.Deadline, c.ChoreStatus, c.Points, f.MemberName " +
                     "FROM Chores c " +
                     "JOIN FamilyMembers f ON c.MemberId = f.MemberId";
        try (PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)) {
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                int choreId = rs.getInt("ChoreId");
                String choreName = rs.getString("ChoreName");
                String deadline = rs.getString("Deadline");
                String status = rs.getString("ChoreStatus");
                 int points = rs.getInt("Points");
                String memberName = rs.getString("MemberName");
                
                
                model.addRow(new Object[]{choreId,choreName, deadline, status, points, memberName});
            }
        } catch (SQLException e) {
            handleSQLException(e);
        }
    }
    
     private void handleSQLException(SQLException e) {
        JOptionPane.showMessageDialog(this, "SQL Error: " + e.getMessage(), "SQL Error", JOptionPane.ERROR_MESSAGE);
    }
     
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jChorename = new javax.swing.JLabel();
        jdeadline = new javax.swing.JLabel();
        chorename = new javax.swing.JTextField();
        deadline = new javax.swing.JTextField();
        jBtAdd = new javax.swing.JButton();
        jBtUpdate = new javax.swing.JButton();
        jdelete = new javax.swing.JButton();
        jStatus = new javax.swing.JLabel();
        jbtSave = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jBtback = new javax.swing.JButton();
        jComboBoxStatus = new javax.swing.JComboBox<>();
        jUsername = new javax.swing.JLabel();
        jStatus1 = new javax.swing.JLabel();
        Jpoints = new javax.swing.JTextField();
        jComboBoxfamilyMembers = new javax.swing.JComboBox<>();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Chore Manager");
        setFont(new java.awt.Font("12Akruti Image", 0, 10)); // NOI18N

        jChorename.setText("Chore Name");

        jdeadline.setText("Deadline");

        chorename.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chorenameActionPerformed(evt);
            }
        });

        deadline.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deadlineActionPerformed(evt);
            }
        });

        jBtAdd.setText("Add");
        jBtAdd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtAddActionPerformed(evt);
            }
        });

        jBtUpdate.setText("Update");
        jBtUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtUpdateActionPerformed(evt);
            }
        });

        jdelete.setText("Delete");
        jdelete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdeleteActionPerformed(evt);
            }
        });

        jStatus.setText("Status");

        jbtSave.setText("Save");
        jbtSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbtSaveActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ChoreId", "Chore Name", "Deadline", "Status", "Points", "Assigned to"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jBtback.setText("Back");
        jBtback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtbackActionPerformed(evt);
            }
        });

        jComboBoxStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxStatusActionPerformed(evt);
            }
        });

        jUsername.setText("Family Members");

        jStatus1.setText("Points");

        Jpoints.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                JpointsActionPerformed(evt);
            }
        });

        jComboBoxfamilyMembers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBoxfamilyMembersActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jUsername))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(jStatus)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jComboBoxfamilyMembers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jChorename)
                        .addGap(18, 18, 18)
                        .addComponent(chorename, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jdeadline)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(deadline, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addComponent(jStatus1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(Jpoints, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jBtAdd)
                        .addGap(30, 30, 30)
                        .addComponent(jBtUpdate)
                        .addGap(34, 34, 34)
                        .addComponent(jdelete)))
                .addGap(273, 300, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(304, 304, 304)
                        .addComponent(jBtback)
                        .addGap(18, 18, 18)
                        .addComponent(jbtSave))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 436, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(chorename, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jChorename)
                    .addComponent(jdeadline)
                    .addComponent(deadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jStatus1)
                    .addComponent(Jpoints, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jUsername)
                    .addComponent(jComboBoxfamilyMembers, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jStatus)
                    .addComponent(jComboBoxStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jBtAdd)
                    .addComponent(jBtUpdate)
                    .addComponent(jdelete))
                .addGap(39, 39, 39)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbtSave)
                    .addComponent(jBtback))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chorenameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chorenameActionPerformed
        // TODO add your handling code here:
         deadline.requestFocusInWindow();
    }//GEN-LAST:event_chorenameActionPerformed

    private void jBtAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtAddActionPerformed
        // TODO add your handling code here:
                String selectedMemberName = (String) jComboBoxfamilyMembers.getSelectedItem();
        Integer memberId = familyMemberMap.get(selectedMemberName);
        String choreNameText = chorename.getText();
        String deadlineText = deadline.getText();
        int points = Integer.parseInt(Jpoints.getText());
        String choreStatus = (String) jComboBoxStatus.getSelectedItem();

        if (memberId != null) {
            String sql = "INSERT INTO Chores (MemberId, ChoreName, Deadline, ChoreStatus, Points) VALUES (?, ?, ?, ?, ?)";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, memberId);
                stmt.setString(2, choreNameText);
                stmt.setString(3, deadlineText);
                stmt.setString(4, choreStatus);
                stmt.setInt(5, points);

                stmt.executeUpdate();
                loadChores();
                chorename.setText("");
                deadline.setText("");
                Jpoints.setText("");
                chorename.requestFocusInWindow();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Selected member name not found in the map");
        }

         
       
    }//GEN-LAST:event_jBtAddActionPerformed

                   
    private void jBtUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtUpdateActionPerformed
        // TODO add your handling code here:
     int selectedRowIndex = jTable1.getSelectedRow();
    if (selectedRowIndex == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to update.", "No Selection", JOptionPane.ERROR_MESSAGE);
        return;
    }//GEN-LAST:event_jBtUpdateActionPerformed

      String updatedChoreName = chorename.getText();
    String updatedDeadline = deadline.getText();
    String updatedStatus=(String)jComboBoxStatus.getSelectedItem();
    int updatedPoints = Integer.parseInt(Jpoints.getText());
        String selectedMemberName = (String) jComboBoxfamilyMembers.getSelectedItem();
        Integer updatedMemberId = familyMemberMap.get(selectedMemberName);

    // Check if both fields are filled
    if (updatedChoreName.isEmpty() || updatedDeadline.isEmpty()||updatedStatus.isEmpty() || updatedMemberId == null) {
        JOptionPane.showMessageDialog(this, "Please fill in required fields to update.", "Input Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    // Get the table model
   int choreId = (int) jTable1.getValueAt(selectedRowIndex, 0);
    String sql = "UPDATE Chores SET ChoreName = ?, Deadline = ?, ChoreStatus=? ,Points = ?, MemberId = ? WHERE ChoreId = ?";
    try (Connection conn = DBConnection.getConnection(); 
            PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, updatedChoreName);
        stmt.setString(2, updatedDeadline);
        stmt.setString(3, updatedStatus);
        
        stmt.setInt(4, updatedPoints);
            stmt.setInt(5, updatedMemberId);
            stmt.setInt(6, choreId);
            stmt.executeUpdate();
        loadChores();
        chorename.setText("");
        deadline.setText("");
        Jpoints.setText("");
        chorename.requestFocusInWindow();
    } catch (SQLException e) {
        handleSQLException(e);
    }
}
    private void jdeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdeleteActionPerformed
        // TODO add your handling code here:
         int selectedRowIndex = jTable1.getSelectedRow();
    if (selectedRowIndex == -1) {
        JOptionPane.showMessageDialog(this, "Please select a row to delete.", "No Selection", JOptionPane.ERROR_MESSAGE);
        return;
    }//GEN-LAST:event_jdeleteActionPerformed

   int choreId = (int) jTable1.getValueAt(selectedRowIndex, 0);
    String sql = "DELETE FROM Chores WHERE ChoreId = ?";
    try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, choreId);
        stmt.executeUpdate();
        loadChores();
        chorename.setText("");
        deadline.setText("");
        Jpoints.setText("");
        chorename.requestFocusInWindow();
    } catch (SQLException e) {
        handleSQLException(e);
    }
} 
    
   
    private void jBtbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtbackActionPerformed
        // TODO add your handling code here:
        this.dispose();
    
    // Open the dashboard window
    DashBoard dashboard = new DashBoard();
    dashboard.setVisible(true);
   
    }//GEN-LAST:event_jBtbackActionPerformed

    private void jbtSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbtSaveActionPerformed
      
          DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
    
    // Get the number of rows in the table
    int rowCount = model.getRowCount();
    
    // Iterate over the rows of the table
    for (int i = 0; i < rowCount; i++) {
        // Get the values from each column of the current row
        int choreId = (int) model.getValueAt(i, 0);
        String choreName = model.getValueAt(i, 1).toString();
        String deadline = model.getValueAt(i, 2).toString();
        String status = model.getValueAt(i, 3).toString();
        int points = Integer.parseInt(model.getValueAt(i, 4).toString());
          int memberId = familyMemberMap.get(model.getValueAt(i, 5).toString());
              // Assuming the username is in the fourth column
        
         updateChore(choreId, choreName, deadline, status, points, memberId);
        
        // Calculate rewards or penalties based on completion status
        if (status.equals("Completed")) {
            String currentDate = java.time.LocalDate.now().toString();
            if (currentDate.compareTo(deadline) <= 0) {
                // Completed on time, add points as reward
                addReward(memberId, choreName, points);
            } else {
                // Missed deadline, subtract points as penalty
                addPenalty(memberId, choreName, points);
            }
        }
    }

    DashBoard dashboard = new DashBoard();
    dashboard.setVisible(true);
    this.dispose();
    }//GEN-LAST:event_jbtSaveActionPerformed
    
    private void updateChore(int choreId, String choreName, String deadline, String status, int points, int memberId) {
    String sql = "UPDATE Chores SET ChoreName = ?, Deadline = ?, ChoreStatus = ?, Points = ?, MemberId = ? WHERE ChoreId = ?";
    try (Connection conn = DBConnection.getConnection(); 
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, choreName);
        stmt.setString(2, deadline);
        stmt.setString(3, status);
        stmt.setInt(4, points);
        stmt.setInt(5, memberId);
        stmt.setInt(6, choreId);
        stmt.executeUpdate();
    } catch (SQLException e) {
        handleSQLException(e);
    }
}

private void addReward(int memberId, String choreName, int points) {
    String rewardName = "Reward for completing " + choreName + " on time";
    String sql = "SELECT * FROM Rewards WHERE MemberId = ? AND RewardName = ?";
    
    try (Connection conn = DBConnection.getConnection(); 
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, memberId);
        stmt.setString(2, rewardName);
        
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            // Update existing reward entry
            int existingPoints = rs.getInt("Points");
            int updatedPoints = existingPoints + points;
            
            String updateSql = "UPDATE Rewards SET Points = ? WHERE MemberId = ? AND RewardName = ?";
            try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                updateStmt.setInt(1, updatedPoints);
                updateStmt.setInt(2, memberId);
                updateStmt.setString(3, rewardName);
                updateStmt.executeUpdate();
            }
        } else {
            // Insert new reward entry
            String insertSql = "INSERT INTO Rewards (MemberId, RewardName, Points) VALUES (?, ?, ?)";
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setInt(1, memberId);
                insertStmt.setString(2, rewardName);
                insertStmt.setInt(3, points);
                insertStmt.executeUpdate();
            }
        }
    } catch (SQLException e) {
        handleSQLException(e);
    }
}

private void addPenalty(int memberId, String choreName, int points) {
    String penaltyName = "Penalty for missing " + choreName + " deadline";
    String sql = "SELECT * FROM Penalties WHERE MemberId = ? AND PenaltyName = ?";
    
    try (Connection conn = DBConnection.getConnection(); 
         PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, memberId);
        stmt.setString(2, penaltyName);
        
        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            // Update existing penalty entry
            int existingPoints = rs.getInt("Points");
            int updatedPoints = existingPoints + points;
            
            String updateSql = "UPDATE Penalties SET Points = ? WHERE MemberId = ? AND PenaltyName = ?";
            try (PreparedStatement updateStmt = conn.prepareStatement(updateSql)) {
                updateStmt.setInt(1, updatedPoints);
                updateStmt.setInt(2, memberId);
                updateStmt.setString(3, penaltyName);
                updateStmt.executeUpdate();
            }
        } else {
            // Insert new penalty entry
            String insertSql = "INSERT INTO Penalties (MemberId, PenaltyName, Points) VALUES (?, ?, ?)";
            try (PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
                insertStmt.setInt(1, memberId);
                insertStmt.setString(2, penaltyName);
                insertStmt.setInt(3, points);
                insertStmt.executeUpdate();
            }
        }
    } catch (SQLException e) {
        handleSQLException(e);
    }
}

    
    private void jComboBoxStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxStatusActionPerformed
        int selectedRowIndex = jTable1.getSelectedRow();
    if (selectedRowIndex == -1) {
        return;
    }

    String selectedStatus = (String) jComboBoxStatus.getSelectedItem();
    //jTable1.setValueAt(selectedStatus, selectedRowIndex, 3); // Assuming the status is in the 4th column (index 3)

    int choreId = (int) jTable1.getValueAt(selectedRowIndex, 0); // Assuming ChoreId is in the 1st column (index 0)
    String sql = "UPDATE Chores SET ChoreStatus = ? WHERE ChoreId = ?";
    try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setString(1, selectedStatus);
        stmt.setInt(2, choreId);
        stmt.executeUpdate();
        loadChores();
    // Update Rewards and Penalties based on completion status
        if (selectedStatus.equals("Completed")) {
            // Get chore details from jTable1
            String choreName = (String) jTable1.getValueAt(selectedRowIndex, 1);
            int points = (int) jTable1.getValueAt(selectedRowIndex, 4);
            int memberId = familyMemberMap.get((String) jTable1.getValueAt(selectedRowIndex, 5));

            String currentDate = java.time.LocalDate.now().toString();
            if (currentDate.compareTo((String) jTable1.getValueAt(selectedRowIndex, 2)) <= 0) {
                // Completed on time, add points as reward
                addReward(memberId, choreName, points);
            } else {
                // Missed deadline, subtract points as penalty
                addPenalty(memberId, choreName, points);
            }
        }
    }   catch (SQLException ex) {
            Logger.getLogger(ChoreManager.class.getName()).log(Level.SEVERE, null, ex);
        }
    
    }//GEN-LAST:event_jComboBoxStatusActionPerformed

    private void JpointsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_JpointsActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_JpointsActionPerformed

    private void jComboBoxfamilyMembersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBoxfamilyMembersActionPerformed
       // String selectedMember = (String) jComboBoxfamilyMembers.getSelectedItem();
       // System.out.println("Selected Family Member: " + selectedMember);
    }//GEN-LAST:event_jComboBoxfamilyMembersActionPerformed

    private void deadlineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deadlineActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_deadlineActionPerformed
 
    
    private void populateStatusComboBox() {
    jComboBoxStatus.addItem("Not Started");
    jComboBoxStatus.addItem("In Progress");
    jComboBoxStatus.addItem("Completed");
    
}
    
    // Get the table model
   
          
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
                if ("Windows".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ChoreManager.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> {
            new ChoreManager().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField Jpoints;
    private javax.swing.JTextField chorename;
    private javax.swing.JTextField deadline;
    private javax.swing.JButton jBtAdd;
    private javax.swing.JButton jBtUpdate;
    private javax.swing.JButton jBtback;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jChorename;
    private javax.swing.JComboBox<String> jComboBoxStatus;
    private javax.swing.JComboBox<String> jComboBoxfamilyMembers;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel jStatus;
    private javax.swing.JLabel jStatus1;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel jUsername;
    private javax.swing.JButton jbtSave;
    private javax.swing.JLabel jdeadline;
    private javax.swing.JButton jdelete;
    // End of variables declaration//GEN-END:variables
}

