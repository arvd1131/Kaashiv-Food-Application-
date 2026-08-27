package main;

import java.sql.*;
import SourcePackages.*;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Dashboard extends javax.swing.JFrame {

    public Dashboard() {
        initComponents();

        IMAGES();
        LOAD();
        LoadTable();
    }

    public void IMAGES() {

        ImageIcon imageIcon = new ImageIcon(getClass().getResource("/Images/employee.png"));
        Image image = imageIcon.getImage().getScaledInstance(this.emp.getWidth(),
                this.emp.getHeight(),
                Image.SCALE_SMOOTH);
        this.emp.setIcon(new ImageIcon(image));

        ImageIcon imageIcon1 = new ImageIcon(getClass().getResource("/Images/customer.jpg"));
        Image image1 = imageIcon1.getImage().getScaledInstance(this.cus.getWidth(),
                this.cus.getHeight(),
                Image.SCALE_SMOOTH);
        this.cus.setIcon(new ImageIcon(image1));

        ImageIcon imageIcon2 = new ImageIcon(getClass().getResource("/Images/food.png"));
        Image image2 = imageIcon2.getImage().getScaledInstance(this.food.getWidth(),
                this.food.getHeight(),
                Image.SCALE_SMOOTH);
        this.food.setIcon(new ImageIcon(image2));

        ImageIcon imageIcon3 = new ImageIcon(getClass().getResource("/Images/billing.jpg"));
        Image image3 = imageIcon3.getImage().getScaledInstance(this.billing.getWidth(),
                this.billing.getHeight(),
                Image.SCALE_SMOOTH);
        this.billing.setIcon(new ImageIcon(image3));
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

                this.jLabel10.setText(String.valueOf(count));
            }

            resultSet.close();
            preparedStatement.close();

            // Customer Count
            String sql1 = "SELECT COUNT(*) AS COUNT FROM tbl_customer";

            PreparedStatement preparedStatement1
                    = connection.prepareStatement(sql1);

            ResultSet resultSet1
                    = preparedStatement1.executeQuery();

            if (resultSet1.next()) {

                int count = resultSet1.getInt("COUNT");

                this.jLabel12.setText(String.valueOf(count));
            }

            resultSet1.close();
            preparedStatement1.close();

            // Food Count
            String sql2 = "SELECT COUNT(*) AS COUNT FROM tbl_food";

            PreparedStatement preparedStatement2
                    = connection.prepareStatement(sql2);

            ResultSet resultSet2
                    = preparedStatement2.executeQuery();

            if (resultSet2.next()) {

                int count = resultSet2.getInt("COUNT");

                this.jLabel14.setText(String.valueOf(count));
            }

            resultSet2.close();
            preparedStatement2.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());

            e.printStackTrace();
        }
    }

    public void LoadTable() {
        try (Connection connection = JDBC.connectionDatabase()) {

            String sql = "SELECT employeeID AS id, "
                    + "employeeName AS name, "
                    + "employeePhone AS phone, "
                    + "employeeRole AS role "
                    + "FROM tbl_employee";

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            DefaultTableModel defaultTableModel
                    = new DefaultTableModel(
                            new String[]{"ID", "NAME", "PHONE", "ROLE"}, 0);

            while (resultSet.next()) {

                String id = resultSet.getString("id");
                String name = resultSet.getString("name");
                String phone = resultSet.getString("phone");
                String role = resultSet.getString("role");

                defaultTableModel.addRow(
                        new Object[]{id, name, phone, role});
            }

            empt.setModel(defaultTableModel);
  
            resultSet.close();
            preparedStatement.close();
            
            
            //CUSTOMER FOODTABLE LOAD
            String sql1 = "SELECT customerID AS id, "
                    + "customerName AS name, "
                    + "customerEmail AS email, "
                    + "customerPhone AS phone "
                    + "FROM tbl_customer";

            PreparedStatement preparedStatement1 = connection.prepareStatement(sql1);
            ResultSet resultSet1 = preparedStatement1.executeQuery();

            DefaultTableModel defaultTableModel1
                    = new DefaultTableModel(
                            new String[]{"ID", "NAME", "PHONE", "PHONE"}, 0);

            while (resultSet1.next()) {

                String id = resultSet1.getString("id");
                String name = resultSet1.getString("name");
                String email = resultSet1.getString("email");
                String phone = resultSet1.getString("phone");

                defaultTableModel1.addRow(
                        new Object[]{id, name, email, phone});
            }

            cust.setModel(defaultTableModel1);

            resultSet1.close();
            preparedStatement1.close();
            
            // FOOD TABLE LOAD
            String sql2 = "SELECT employeeID AS id, "
            + "foodName AS name, "
            + "foodStock AS stock "
            + "FROM tbl_food";

            PreparedStatement preparedStatement2 = connection.prepareStatement(sql2);
            ResultSet resultSet2 = preparedStatement2.executeQuery();

            DefaultTableModel defaultTableModel2
                    = new DefaultTableModel(
                            new String[]{"ID", "NAME", "STOCK"}, 0);

            while (resultSet2.next()) {

                String id = resultSet2.getString("id");
                String name = resultSet2.getString("name");
                String stock = resultSet2.getString("stock");
//                String role = resultSet.getString("role");

                defaultTableModel2.addRow(
                        new Object[]{id, name, stock});
            }

            foodt.setModel(defaultTableModel2);

            resultSet2.close();
            preparedStatement2.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this, e.getMessage());
            System.err.println(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        cust = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        foodt = new javax.swing.JTable();
        jScrollPane4 = new javax.swing.JScrollPane();
        empt = new javax.swing.JTable();
        emp = new javax.swing.JLabel();
        cus = new javax.swing.JLabel();
        food = new javax.swing.JLabel();
        billing = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("DashBoard");

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel1.setText("Employee");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel2.setText("Food");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel3.setText("Billing");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabel4.setText("Customer");

        cust.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(cust);

        foodt.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane3.setViewportView(foodt);

        empt.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane4.setViewportView(empt);

        emp.setBackground(new java.awt.Color(255, 255, 255));
        emp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                empMouseClicked(evt);
            }
        });

        cus.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cusMouseClicked(evt);
            }
        });

        food.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                foodMouseClicked(evt);
            }
        });

        billing.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                billingMouseClicked(evt);
            }
        });

        jLabel9.setText("TOTAL Employee");

        jLabel10.setText("jLabel10");

        jLabel11.setText("TOTAL CUSTOMER");

        jLabel12.setText("jLabel10");

        jLabel13.setText("TOTAL FOOD");

        jLabel14.setText("jLabel10");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(147, 147, 147)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(153, 153, 153)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(80, 80, 80))
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(emp, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)))
                .addGap(164, 164, 164)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cus, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addComponent(food, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(124, 124, 124)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addComponent(billing, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emp, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cus, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(food, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(billing, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(jLabel14))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 41, Short.MAX_VALUE)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel9)
                                .addComponent(jLabel10))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jLabel11)))
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 134, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))))
                .addGap(34, 34, 34))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void empMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_empMouseClicked
        // TODO add your handling code here:
        dispose();
        new Employee().setVisible(true);
    }//GEN-LAST:event_empMouseClicked

    private void cusMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cusMouseClicked
        // TODO add your handling code here:
        dispose();
        new Customer().setVisible(true);
    }//GEN-LAST:event_cusMouseClicked

    private void foodMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_foodMouseClicked
        // TODO add your handling code here:
        dispose();
        new Food().setVisible(true);
    }//GEN-LAST:event_foodMouseClicked

    private void billingMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_billingMouseClicked
        // TODO add your handling code here:
        dispose();
        new Billing().setVisible(true);
    }//GEN-LAST:event_billingMouseClicked

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel billing;
    private javax.swing.JLabel cus;
    private javax.swing.JTable cust;
    private javax.swing.JLabel emp;
    private javax.swing.JTable empt;
    private javax.swing.JLabel food;
    private javax.swing.JTable foodt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    // End of variables declaration//GEN-END:variables
}
