package main;

import java.sql.*;
import SourcePackages.*;
import java.awt.Image;
import java.text.SimpleDateFormat;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Employee extends javax.swing.JFrame {

    public Employee() {
        initComponents();

        CLEAR();
        IMAGES();
        LOAD();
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
            String sql = "SELECT COUNT(*) AS COUNT FROM tbl_employee";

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
            String sql1 = "SELECT employeeID AS id, "
                    + "employeeName AS name, "
                    + "employeeEmail AS email, "
                    + "employeePassword AS password, "
                    + "employeePhone AS phone, "
                    + "employeeRole AS role, "
                    + "IDT AS idt "
                    + "FROM tbl_employee";

            PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
            ResultSet resultSet1 = preparedStatement1.executeQuery();

            DefaultTableModel defaultTableModel
                    = new DefaultTableModel(
                            new String[]{"ID", "NAME", "E-MAIL", "PHONE", "PASSDWORD", "ROLE", "IDT"}, 0);

            while (resultSet1.next()) {

                String id = resultSet1.getString("id");
                String name = resultSet1.getString("name");
                String email = resultSet1.getString("email");
                String password = resultSet1.getString("password");
                String phone = resultSet1.getString("phone");
                String role = resultSet1.getString("role");
                String idt = resultSet1.getString("idt");

                defaultTableModel.addRow(
                        new Object[]{id, name, email, password, phone, role, idt});
            }

            EMPT.setModel(defaultTableModel);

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

        jScrollPane1 = new javax.swing.JScrollPane();
        EMPT = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Employee");
        setMinimumSize(new java.awt.Dimension(1200, 500));

        EMPT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(EMPT);

        jLabel1.setText("EMPLOYEE ID");

        jLabel2.setText("EMPLOYEE NAME");

        jLabel3.setText("EMPLOYEE EMAIL");

        jLabel4.setText("EMPLOYEE PASSWORD");

        jLabel5.setText("EMPLOYEE PHONE");

        jLabel6.setText("ROLE");

        jLabel7.setText("IDT");

        jLabel8.setText("jLabel8");

        jLabel9.setText("jLabel9");

        jLabel10.setText("WELCOME");

        jLabel11.setText("EMPLOYEE TABLE");

        jLabel12.setText("TOTAL EMLOYEE");

        jLabel13.setText("TOTAL");

        jLabel14.setText("jLabel14");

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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7))
                                .addGap(37, 37, 37)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextField5, javax.swing.GroupLayout.DEFAULT_SIZE, 154, Short.MAX_VALUE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(18, 18, 18)
                                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(66, 66, 66)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addGap(43, 43, 43)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel3)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 740, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11)
                        .addGap(237, 237, 237)
                        .addComponent(jLabel12)
                        .addGap(29, 29, 29)
                        .addComponent(jLabel13)
                        .addGap(167, 167, 167))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(440, 440, 440)
                        .addComponent(jLabel10)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel11)))
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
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
                            .addComponent(jButton6))
                        .addContainerGap())))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:\
        String employeeID = this.jTextField1.getText().trim();
        String employeeName = this.jTextField2.getText().trim();
        String employeeEmail = this.jTextField3.getText().trim();
        String employeePassword = this.jTextField4.getText().trim();
        String employeePhone = this.jTextField5.getText().trim();
        String DateTime = this.jLabel9.getText().trim();

        if (employeeID.isEmpty()
                || employeeName.isEmpty()
                || employeeEmail.isEmpty()
                || employeePassword.isEmpty()
                || employeePhone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All Fields Are Required");

        } else if (!REGEX.isValidEmpId(employeeID)) {

            JOptionPane.showMessageDialog(this,
                    "Employee ID format must be like EMP0001");

        } else if (!REGEX.isValidName(employeeName)) {

            JOptionPane.showMessageDialog(this,
                    "Enter Valid Employee Name");

        } else if (!REGEX.isValidEmail(employeeEmail)) {

            JOptionPane.showMessageDialog(this,
                    "Enter Valid Email Address");

        } else if (!REGEX.isValidPassword(employeePassword)) {

            JOptionPane.showMessageDialog(this,
                    "Password must contain:\n"
                    + "• Uppercase Letter\n"
                    + "• Lowercase Letter\n"
                    + "• Number\n"
                    + "• Special Character");

        } else if (!REGEX.isValidPhone(employeePhone)) {

            JOptionPane.showMessageDialog(this,
                    "Phone Number must contain 10 digits");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Validation Success");

        }

        String employee_role;
        if (employeeEmail.endsWith(".a@gmail.com")) {
            employee_role = "admin";
        } else if (employeeEmail.endsWith(".e@gmail.com")) {
            employee_role = "employee";
        } else {
            JOptionPane.showMessageDialog(this, "Email must end with .a@gmail.com (for admin) or .e@gmail.com (for employee)");
            return;
        }

        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_InsertEmployee(?,?,?,?,?,?,?,?)}";

            CallableStatement cs = connection.prepareCall(sql);

            cs.setString(1, employeeID);
            cs.setString(2, employeeName);
            cs.setString(3, employeeEmail);
            cs.setString(4, employeePassword);
            cs.setString(5, employeePhone);
            cs.setString(6, employee_role);
            cs.setString(7, DateTime);

// OUTPUT
            cs.registerOutParameter(8, java.sql.Types.VARCHAR);

            cs.execute();

            String result = cs.getString(8);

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

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        String employeeID = jTextField1.getText().trim();

// VALIDATION
        if (employeeID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee ID is required");
            return;
        }

        if (!REGEX.isValidEmpId(employeeID)) {
            JOptionPane.showMessageDialog(this, "Employee ID must be like EMP0001");
            return;
        }

        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_GetEmployee(?, ?)}";

            CallableStatement cs = connection.prepareCall(sql);

            // INPUT
            cs.setString(1, employeeID);

            // OUTPUT
            cs.registerOutParameter(2, java.sql.Types.VARCHAR);

            // EXECUTE (IMPORTANT)
            boolean hasResultSet = cs.execute();

            // READ RESULT SET
            if (hasResultSet) {
                ResultSet rs = cs.getResultSet();

                if (rs.next()) {
                    jTextField1.setText(rs.getString("employeeID"));
                    jTextField2.setText(rs.getString("employeeName"));
                    jTextField5.setText(rs.getString("employeePhone"));
                    jTextField4.setText(AES.decrypt(rs.getString("employeePassword")));
                    jTextField3.setText(rs.getString("employeeEmail"));
                    jLabel8.setText(rs.getString("employeeRole"));
                }

                rs.close();
            }

            // READ OUTPUT PARAMETER
            String result = cs.getString(2);
            JOptionPane.showMessageDialog(this, result);

            cs.close();
        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());

        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        String employeeID = jTextField1.getText().trim();

// VALIDATION
        if (employeeID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee ID is required");
            return;
        }

        if (!REGEX.isValidEmpId(employeeID)) {
            JOptionPane.showMessageDialog(this, "Employee ID must be like EMP0001");
            return;
        }

// VALIDATION
        if (employeeID.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Employee ID is required");
            return;
        }

        if (!REGEX.isValidEmpId(employeeID)) {
            JOptionPane.showMessageDialog(this, "Employee ID must be like EMP0001");
            return;
        }

        int conform = JOptionPane.showConfirmDialog(
                this,
                "Are You Want To Delete This Employee.?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (conform != JOptionPane.YES_OPTION) {
            return;
        }
        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_DeleteEmployee(?, ?)}";

            CallableStatement callableStatement = connection.prepareCall(sql);

            // INPUT PARAMETER
            callableStatement.setString(1, employeeID);

            // OUTPUT PARAMETER
            callableStatement.registerOutParameter(2, java.sql.Types.VARCHAR);

            // EXECUTE SP
            callableStatement.execute();

            // OUTPUT MESSAGE
            String result = callableStatement.getString(2);

            JOptionPane.showMessageDialog(this, result);

            CLEAR();
            callableStatement.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());

        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        String employeeID = this.jTextField1.getText().trim();
        String employeeName = this.jTextField2.getText().trim();
        String employeeEmail = this.jTextField3.getText().trim();
        String employeePassword = this.jTextField4.getText().trim();
        String employeePhone = this.jTextField5.getText().trim();
        String DateTime = this.jLabel9.getText().trim();

        if (employeeID.isEmpty()
                || employeeName.isEmpty()
                || employeeEmail.isEmpty()
                || employeePassword.isEmpty()
                || employeePhone.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "All Fields Are Required");

        } else if (!REGEX.isValidEmpId(employeeID)) {

            JOptionPane.showMessageDialog(this,
                    "Employee ID format must be like EMP0001");

        } else if (!REGEX.isValidName(employeeName)) {

            JOptionPane.showMessageDialog(this,
                    "Enter Valid Employee Name");

        } else if (!REGEX.isValidEmail(employeeEmail)) {

            JOptionPane.showMessageDialog(this,
                    "Enter Valid Email Address");

        } else if (!REGEX.isValidPassword(employeePassword)) {

            JOptionPane.showMessageDialog(this,
                    "Password must contain:\n"
                    + "• Uppercase Letter\n"
                    + "• Lowercase Letter\n"
                    + "• Number\n"
                    + "• Special Character");

        } else if (!REGEX.isValidPhone(employeePhone)) {

            JOptionPane.showMessageDialog(this,
                    "Phone Number must contain 10 digits");

        } else {

            JOptionPane.showMessageDialog(this,
                    "Validation Success");

        }

        String employee_role;
        if (employeeEmail.endsWith(".a@gmail.com")) {
            employee_role = "admin";
        } else if (employeeEmail.endsWith(".e@gmail.com")) {
            employee_role = "employee";
        } else {
            JOptionPane.showMessageDialog(this, "Email must end with .a@gmail.com (for admin) or .e@gmail.com (for employee)");
            return;
        }

        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "{CALL sp_UpdateEmployee(?,?,?,?,?,?,?,?)}";

            CallableStatement cs = connection.prepareCall(sql);

            cs.setString(1, employeeID);
            cs.setString(2, employeeName);
            cs.setString(3, employeeEmail);
            cs.setString(4, employeePassword);
            cs.setString(5, employeePhone);
            cs.setString(6, employee_role);
            cs.setString(7, DateTime);

// OUTPUT
            cs.registerOutParameter(8, java.sql.Types.VARCHAR);

            cs.execute();

            String result = cs.getString(8);

// SHOW ACTUAL RESULT FROM SQL
            JOptionPane.showMessageDialog(this, result);

// ONLY SUCCESS IF INSERT HAPPENED
            if (result.equalsIgnoreCase("DATA UPDATED SUCCESSFULLY")) {
                CLEAR();
                LOAD();
            }

        } catch (Exception e) {

            System.err.println(e);
            JOptionPane.showMessageDialog(this,
                    "Error: " + e.getMessage());

        }
    }//GEN-LAST:event_jButton2ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Employee().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable EMPT;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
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
