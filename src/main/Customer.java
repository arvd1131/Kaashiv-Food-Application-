package main;

import java.sql.*;
import SourcePackages.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Customer extends javax.swing.JFrame {

    public Customer() {
        initComponents();
        
        CLEAR();
        LOAD();
        IMAGES();
        DateTime();
    }
    
    public void CLEAR() {
        jTextField1.setText(" ");
        jTextField2.setText(" ");
        jTextField3.setText(" ");
        jTextField4.setText(" ");
        jTextField5.setText(" ");
    }

    public void IMAGES() {
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/Images/employee.png"));
        Image image = imageIcon.getImage().getScaledInstance(this.jLabel14.getWidth(),
                this.jLabel14.getHeight(),
                Image.SCALE_SMOOTH);
        this.jLabel14.setIcon(new ImageIcon(image));
    }

    public void LOAD() {

        try (Connection connection = JDBC.connectionDatabase()) {

            // Employee Count
            String sql = "SELECT COUNT(*) AS COUNT FROM tbl_customer";

            PreparedStatement preparedStatement
                    = connection.prepareStatement(sql);

            ResultSet resultSet
                    = preparedStatement.executeQuery();

            if (resultSet.next()) {

                int count = resultSet.getInt("COUNT");

                this.jLabel13.setText(String.valueOf(count));
            }

            resultSet.close();
            preparedStatement.close();

            //TABLE LOAD
            String sql1 = "SELECT customerID AS id, "
                    + "customerName AS name, "
                    + "customerEmail AS email, "
                    + "customerPassword AS password, "
                    + "customerPhone AS phone, "
                    + "IDT AS idt "
                    + "FROM tbl_customer";

            PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
            ResultSet resultSet1 = preparedStatement1.executeQuery();

            DefaultTableModel defaultTableModel
                    = new DefaultTableModel(
                            new String[]{"ID", "NAME", "E-MAIL", "PHONE", "PASSDWORD", "IDT"}, 0);

            while (resultSet1.next()) {

                String id = resultSet1.getString("id");
                String name = resultSet1.getString("name");
                String email = resultSet1.getString("email");
                String password = resultSet1.getString("password");
                String phone = resultSet1.getString("phone");
//                String role = resultSet1.getString("role");
                String idt = resultSet1.getString("idt");

                defaultTableModel.addRow(
                        new Object[]{id, name, email, password, phone, idt});
            }

            CUST.setModel(defaultTableModel);

            resultSet1.close();
            preparedStatement1.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());
        }
    }

    public void DateTime() {
        java.util.Date date = new java.util.Date();
        SimpleDateFormat date_Formate = new SimpleDateFormat("yyyy-MM-dd hh-mm-ss a");
        String newdate = date_Formate.format(date);
        this.jLabel9.setText(newdate);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField5 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        CUST = new javax.swing.JTable();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Customer");
        setMaximumSize(new java.awt.Dimension(1280, 539));
        setMinimumSize(new java.awt.Dimension(1280, 539));
        setResizable(false);

        jLabel3.setText("CUSTOMER ID");

        jLabel4.setText("CUSTOMER NAME");

        jLabel5.setText("CUSTOMER EMAIL");

        jLabel6.setText("CUSTOMER PASSWORD");

        jLabel7.setText("CUSTOMER PHONE");

        jLabel8.setText("IDT");

        jLabel9.setText("jLabel9");

        jButton1.setText("ADD");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("UPDATE");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("DELETE");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("GET");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("CLEAR");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("EXIT");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        CUST.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(CUST);

        jLabel11.setText("CUSTOMER TABLE");

        jLabel12.setText("TOTAL CUSTOMER");

        jLabel13.setText("TOTAL");

        jLabel10.setText("WELCOME");

        jLabel14.setText("jLabel14");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(34, 34, 34)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel8))
                                        .addGap(37, 37, 37)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jTextField5)
                                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addGap(18, 18, 18)
                                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(66, 66, 66)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(43, 43, 43)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addGap(43, 43, 43)
                                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton1)
                                    .addComponent(jButton5))
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jButton6)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jButton2)
                                        .addGap(45, 45, 45)
                                        .addComponent(jButton3)
                                        .addGap(42, 42, 42)
                                        .addComponent(jButton4)))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(505, 505, 505)
                                .addComponent(jLabel11)
                                .addGap(237, 237, 237)
                                .addComponent(jLabel12)
                                .addGap(29, 29, 29)
                                .addComponent(jLabel13)
                                .addGap(167, 167, 167))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(485, 485, 485)
                                .addComponent(jLabel10)))))
                .addGap(47, 47, 47))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel11)))
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(52, 52, 52)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(jLabel9))
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2)
                            .addComponent(jButton3)
                            .addComponent(jButton4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton5)
                            .addComponent(jButton6))))
                .addContainerGap(110, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:\
        String customerID = this.jTextField1.getText().trim();
        String customerName = this.jTextField2.getText().trim();
        String customerEmail = this.jTextField3.getText().trim();
        String customerPassword = this.jTextField4.getText().trim();
        String customerPhone = this.jTextField5.getText().trim();
        String DateTime = this.jLabel9.getText().trim();

        if (customerID.isEmpty()
            || customerName.isEmpty()
            || customerEmail.isEmpty()
            || customerPassword.isEmpty()
            || customerPhone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                "All Fields Are Required");

        } else if (!REGEX.isValidEmpId(customerID)) {

            JOptionPane.showMessageDialog(this,
                "Employee ID format must be like CUS0001");

        } else if (!REGEX.isValidName(customerName)) {

            JOptionPane.showMessageDialog(this,
                "Enter Valid Customer Name");

        } else if (!REGEX.isValidEmail(customerEmail)) {

            JOptionPane.showMessageDialog(this,
                "Enter Valid Email Address");

        } else if (!REGEX.isValidPassword(customerPassword)) {

            JOptionPane.showMessageDialog(this,
                "Password must contain:\n"
                + "• Uppercase Letter\n"
                + "• Lowercase Letter\n"
                + "• Number\n"
                + "• Special Character");

        } else if (!REGEX.isValidPhone(customerPhone)) {

            JOptionPane.showMessageDialog(this,
                "Phone Number must contain 10 digits");

        } else {

            JOptionPane.showMessageDialog(this,
                "Validation Success");

        }

        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_AddCustomer(?,?,?,?,?,?,?)}";

            CallableStatement cs = connection.prepareCall(sql);

            cs.setString(1, customerID);
            cs.setString(2, customerName);
            cs.setString(3, customerEmail);
            cs.setString(4, customerPassword);
            cs.setString(5, customerPhone);

            cs.setString(6, DateTime);

            // OUTPUT
            cs.registerOutParameter(7, java.sql.Types.VARCHAR);

            cs.execute();

            String result = cs.getString(7);

            // SHOW ACTUAL RESULT FROM SQL
            JOptionPane.showMessageDialog(this, result);

            // ONLY SUCCESS IF INSERT HAPPENED
            if (result.equalsIgnoreCase("DATA ENTERED SUCCESSFULLY")) {
                CLEAR();
                LOAD();
            }

        } catch (Exception e) {

            System.err.println(e);
            JOptionPane.showMessageDialog(this,
                "Error: " + e.getMessage());

        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        //        String employeeID = this.jTextField1.getText().trim();
        //        String employeeName = this.jTextField2.getText().trim();
        //        String employeeEmail = this.jTextField3.getText().trim();
        //        String employeePassword = this.jTextField4.getText().trim();
        //        String employeePhone = this.jTextField5.getText().trim();
        //        String idt = this.jLabel9.getText().trim();
        //
        //// VALIDATION
        //        if (employeeID.isEmpty() || employeeName.isEmpty()
            //                || employeeEmail.isEmpty() || employeePassword.isEmpty()
            //                || employeePhone.isEmpty() || idt.isEmpty()) {
            //
            //            JOptionPane.showMessageDialog(this, "All fields are required");
            //            return;
            //        }
        //
        //// EMPLOYEE ID VALIDATION
        //        if (!REGEX.isValidEmpId(employeeID)) {
            //
            //            JOptionPane.showMessageDialog(
                //                    this,
                //                    "Employee ID must be like EMP0001"
                //            );
            //            return;
            //        }
        //
        //        try (Connection connection = JDBC.connectionDatabase()) {
            //
            //            String sql = "{CALL sp_UpdateEmployee(?, ?, ?, ?, ?, ?, ?, ?)}";
            //
            //            CallableStatement callableStatement
            //                    = connection.prepareCall(sql);
            //
            //            // INPUT PARAMETERS
            //            callableStatement.setString(1, employeeID);
            //            callableStatement.setString(2, employeeName);
            //            callableStatement.setString(3, employeeEmail);
            //            callableStatement.setString(4, employeePassword);
            //            callableStatement.setString(5, employeePhone);
            ////            callableStatement.setString(6, employeeRole);
            //            callableStatement.setString(7, idt);
            //
            //            // OUTPUT PARAMETER
            //            callableStatement.registerOutParameter(
                //                    8,
                //                    java.sql.Types.VARCHAR
                //            );
            //
            //            // EXECUTE
            //            callableStatement.execute();
            //
            //            // GET OUTPUT MESSAGE
            //            String result = callableStatement.getString(8);
            //
            //            JOptionPane.showMessageDialog(this, result);
            //
            //            // OPTIONAL
            //            // LOAD_EMPLOYEE_TABLE();
            //            callableStatement.close();
            //
            //        } catch (Exception e) {
            //
            //            JOptionPane.showMessageDialog(this, e.getMessage());
            //            System.err.println(e.getMessage());
            //
            //        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        String customerID = jTextField1.getText().trim();

        // VALIDATION
        if (customerID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID is required");
            return;
        }

        if (!REGEX.isValidCusId(customerID)) {
            JOptionPane.showMessageDialog(this, "Customer ID must be like CUS0001");
            return;
        }

        // VALIDATION
        if (customerID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Customer ID is required");
            return;
        }

        int conform = JOptionPane.showConfirmDialog(
            this,
            "Are You Want To Delete This Customer.?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (conform != JOptionPane.YES_OPTION) {
            return;
        }
        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL CustomerCustomer(?, ?)}";

            CallableStatement callableStatement = connection.prepareCall(sql);

            // INPUT PARAMETER
            callableStatement.setString(1, customerID);

            // OUTPUT PARAMETER
            callableStatement.registerOutParameter(2, java.sql.Types.VARCHAR);

            // EXECUTE SP
            callableStatement.execute();

            // OUTPUT MESSAGE
            String result = callableStatement.getString(2);

            JOptionPane.showMessageDialog(this, result);

            CLEAR();
            LOAD();
            callableStatement.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());

        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        String customerID = jTextField1.getText().trim();

        // VALIDATION
        if (customerID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee ID is required");
            return;
        }

        if (!REGEX.isValidCusId(customerID)) {
            JOptionPane.showMessageDialog(this, "Employee ID must be like CUS0001");
            return;
        }

        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_GetCustomerById(?, ?)}";

            CallableStatement callableStatement = connection.prepareCall(sql);

            // INPUT PARAMETER
            callableStatement.setString(1, customerID);

            // OUTPUT PARAMETER
            callableStatement.registerOutParameter(2, java.sql.Types.VARCHAR);

            // EXECUTE SP
            ResultSet resultSet = callableStatement.executeQuery();

            // FETCH DATA
            if (resultSet.next()) {

                // DATABASE VALUES -> TEXTFIELDS
                jTextField1.setText(resultSet.getString("customerID"));
                jTextField2.setText(resultSet.getString("customerName"));
                jTextField5.setText(resultSet.getString("customerPhone"));
                jTextField4.setText(resultSet.getString("customerPassword"));
                jTextField3.setText(resultSet.getString("customerEmail"));
            }

            // OUTPUT MESSAGE
            String result = callableStatement.getString(2);

            JOptionPane.showMessageDialog(this, result);

            // CLOSE
            resultSet.close();
            callableStatement.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());

        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        CLEAR();
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        int option = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to logout?",
            "Logout Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) {

            JOptionPane.showMessageDialog(this,
                "Logout Successfully");

            new Login().setVisible(true);
            this.dispose();

        }
    }//GEN-LAST:event_jButton6ActionPerformed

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
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Customer.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Customer().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable CUST;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    // End of variables declaration//GEN-END:variables
}
