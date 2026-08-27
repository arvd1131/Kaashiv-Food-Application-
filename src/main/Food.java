package main;

import java.sql.*;
import SourcePackages.*;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Food extends javax.swing.JFrame {

    public Food() {
        initComponents();

        IMAGES();
        LOAD();
        LOADEMPLOYEE();
    }

    public void IMAGES() {
        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/Images/food.png"));
        Image image = imageIcon.getImage().getScaledInstance(this.jLabel14.getWidth(),
                this.jLabel14.getHeight(),
                Image.SCALE_SMOOTH);
        this.jLabel14.setIcon(new ImageIcon(image));
    }

    public void CLEAR() {
        jTextField1.setText(" ");
        jTextField2.setText(" ");
        jTextField3.setText(" ");
        jTextField4.setText(" ");
        jTextArea1.setText(" ");
    }

    public void LOAD() {

        try (Connection connection = JDBC.connectionDatabase()) {

            // Employee Count
            String sql = "SELECT COUNT(*) AS COUNT FROM tbl_food";

            PreparedStatement preparedStatement
                    = connection.prepareStatement(sql);

            ResultSet resultSet
                    = preparedStatement.executeQuery();

            if (resultSet.next()) {

                int count = resultSet.getInt("COUNT");

                this.jLabel4.setText(String.valueOf(count));
            }

            resultSet.close();
            preparedStatement.close();

            //TABLE LOAD
            String sql1 = "SELECT foodID AS id, "
                    + "employeeID AS empid, "
                    + "foodName AS name, "
                    + "foodPrice AS price, "
                    + "foodStock AS stock, "
                    + "foodImage AS image, "
                    + "IDT AS idt "
                    + "FROM tbl_food";

            PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
            ResultSet resultSet1 = preparedStatement1.executeQuery();

            DefaultTableModel defaultTableModel
                    = new DefaultTableModel(
                            new String[]{"ID", "EMPID", "NAME", "PRICE", "STOCK", "IAMGE", "IDT"}, 0);

            while (resultSet1.next()) {

                String id = resultSet1.getString("id");
                String empid = resultSet1.getString("empid");
                String name = resultSet1.getString("name");
                String email = resultSet1.getString("price");
                String password = resultSet1.getString("stock");
                String phone = resultSet1.getString("image");
                String idt = resultSet1.getString("idt");

                defaultTableModel.addRow(
                        new Object[]{id, empid, name, email, password, phone, idt});
            }

            FOODT.setModel(defaultTableModel);

            resultSet1.close();
            preparedStatement1.close();

            CLEAR();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());
        }
    }

    public void LOADEMPLOYEE() {
        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "SELECT * FROM tbl_employee WHERE employeeRole = 'admin'";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            jComboBox1.removeAllItems();
            jComboBox1.addItem("--ID--");
            while (resultSet.next()) {
                String employee_ID = resultSet.getString("employeeID");
                jComboBox1.addItem(employee_ID);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        FOODT = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        FOODT.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(FOODT);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 70, 640, 472));

        jLabel1.setText("nameadmin");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 90, 110, 20));

        jLabel2.setText("FOOD TABLE");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(688, 42, -1, -1));

        jLabel3.setText("TOTAL FOOD");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1160, 40, -1, -1));

        jLabel4.setText("jLabel4");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(1240, 40, -1, -1));

        jLabel5.setText("EMPLOYEE ID");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 100, -1, -1));

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        getContentPane().add(jComboBox1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, 160, -1));

        jLabel6.setText("FOOD ID ");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 140, -1, -1));
        getContentPane().add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 130, 160, -1));

        jLabel7.setText("FOOD NAME");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 170, -1, -1));
        getContentPane().add(jTextField2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 170, 160, -1));

        jLabel8.setText("FOOD PRICE");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, -1, -1));

        jLabel9.setText("FOOD STOCK");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, -1, -1));

        jLabel10.setText("FOOD IMAGE");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 210, -1, -1));

        jLabel11.setText("FOOD DETAILS");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, -1, -1));

        jLabel12.setText("jLabel12");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 240, 188, 180));

        jLabel14.setText("jLabel14");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 90, 80));
        getContentPane().add(jTextField3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 210, 160, -1));
        getContentPane().add(jTextField4, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 260, 160, -1));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 330, 250, 90));

        jButton1.setText("Add");
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, -1, -1));

        jButton2.setText("Update");
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 470, -1, -1));

        jButton3.setText("Delete");
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 470, -1, -1));

        jButton4.setText("Get");
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 470, -1, -1));

        jButton5.setText("Clear");
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 470, -1, -1));

        jLabel13.setText("WELCOME");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(556, 17, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        // TODO add your handling code here:
        String employeeID = (String) jComboBox1.getSelectedItem();

try (Connection connection = JDBC.connectionDatabase()) {

    String sql = "{CALL sp_GetEmployee(?, ?)}";

    CallableStatement callableStatement = connection.prepareCall(sql);

    // INPUT
    callableStatement.setString(1, employeeID);

    // OUTPUT
    callableStatement.registerOutParameter(2, Types.VARCHAR);

    callableStatement.execute();

    // OUTPUT MESSAGE
    String result = callableStatement.getString(2);

    // GET RESULTSET
    ResultSet resultSet = callableStatement.getResultSet();

    // CHECK NULL
    if (resultSet != null && resultSet.next()) {

        String employeeName = resultSet.getString("employeeName");

        String employeeRole = resultSet.getString("employeeRole");

        jLabel1.setText(employeeName + " - " + employeeRole);

    } else {

        jLabel1.setText("NO DATA FOUND");
    }

    JOptionPane.showMessageDialog(this, result);

    resultSet.close();
    callableStatement.close();

} catch (Exception e) {

    JOptionPane.showMessageDialog(this, e.getMessage());

    System.out.println(e.getMessage());
}
    }//GEN-LAST:event_jComboBox1ActionPerformed

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Food().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable FOODT;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JComboBox<String> jComboBox1;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    // End of variables declaration//GEN-END:variables
}
