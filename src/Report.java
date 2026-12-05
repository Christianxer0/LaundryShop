import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Administrator
 */
public class Report extends javax.swing.JFrame {
    int loginUserId;
    String loginUsername;

    /**
     * Creates new form Report
     */
    public Report(int userId, String username) {
        initComponents();
        this.loginUserId = userId;
        this.loginUsername = username;
        
        setupFilter();
        loadSummary();
        loadReport("All");
}
    public Report() {
        initComponents();
        setupFilter();
        loadSummary();
        loadReport("All");
    }
    
    //FIlter Combos
    private void setupFilter() {
        cmbFilter.removeAllItems();
        cmbFilter.addItem("All");
        cmbFilter.addItem("Pending");
        cmbFilter.addItem("Washing");
        cmbFilter.addItem("Ready");
        cmbFilter.addItem("Completed");
    }
    
    //LOAD SUMMARY
    private void loadSummary() {
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) return;

            // Total Orders (lblOrdersValue)
            try (PreparedStatement pst = conn.prepareStatement("SELECT COUNT(*) FROM tblOrders");
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblOrdersValue.setText(String.valueOf(rs.getInt(1)));
            }

            // Pending Orders (lblPendingValue)
            String sqlPending = "SELECT COUNT(*) FROM tblOrders o " +
                                "INNER JOIN tblStatus st ON o.StatusID = st.StatusID " +
                                "WHERE st.StatusName = 'Pending'";
            try (PreparedStatement pst = conn.prepareStatement(sqlPending);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) lblPendingValue.setText(String.valueOf(rs.getInt(1)));
            }

            // Total Sales/Paid (lblSalesValue)
            String sqlSales = "SELECT SUM(o.Kilo * s.PricePerKilo) " +
                              "FROM tblOrders o " +
                              "INNER JOIN tblServices s ON o.ServiceID = s.ServiceID " +
                              "INNER JOIN tblPaymentStatus ps ON o.PaymentStatusID = ps.PaymentStatusID " +
                              "WHERE ps.PaymentStatusName = 'Paid'";
            try (PreparedStatement pst = conn.prepareStatement(sqlSales);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    double sales = rs.getDouble(1);
                    lblSalesValue.setText("₱" + String.format("%.2f", sales));
                }
            }

            // Unpaid Amount (lblUnpaidValue)
            String sqlUnpaid = "SELECT SUM(o.Kilo * s.PricePerKilo) " +
                               "FROM tblOrders o " +
                               "INNER JOIN tblServices s ON o.ServiceID = s.ServiceID " +
                               "INNER JOIN tblPaymentStatus ps ON o.PaymentStatusID = ps.PaymentStatusID " +
                               "WHERE ps.PaymentStatusName = 'Unpaid'";
            try (PreparedStatement pst = conn.prepareStatement(sqlUnpaid);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    double unpaid = rs.getDouble(1);
                    lblUnpaidValue.setText("₱" + String.format("%.2f", unpaid));
                }
            }

            // Best Service (lblBestService) - TOP 1 sa Access
            String sqlBest = "SELECT TOP 1 s.ServiceName, COUNT(o.OrderID) AS Cnt " +
                             "FROM tblOrders o " +
                             "INNER JOIN tblServices s ON o.ServiceID = s.ServiceID " +
                             "GROUP BY s.ServiceName ORDER BY Cnt DESC";
            try (PreparedStatement pst = conn.prepareStatement(sqlBest);
                 ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    lblBestService.setText(rs.getString("ServiceName"));
                } else {
                    lblBestService.setText("Wala pa");
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Summary Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    //Load Report
    private void loadReport(String statusFilter) {
        String sql = "SELECT o.OrderID, c.FullName, s.ServiceName, o.Kilo, " +
                     "(o.Kilo * s.PricePerKilo) AS Total, st.StatusName, ps.PaymentStatusName, o.PickupDate " +
                     "FROM tblOrders o " +
                     "INNER JOIN tblCustomers c ON o.CustomerID = c.CustomerID " +
                     "INNER JOIN tblServices s ON o.ServiceID = s.ServiceID " +
                     "INNER JOIN tblStatus st ON o.StatusID = st.StatusID " +
                     "INNER JOIN tblPaymentStatus ps ON o.PaymentStatusID = ps.PaymentStatusID ";

        if (!statusFilter.equals("All")) {
            sql += " WHERE st.StatusName = ? ";
        }
        sql += " ORDER BY o.OrderID DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
             
            if (conn == null) return;

            if (!statusFilter.equals("All")) {
                pst.setString(1, statusFilter);
            }

            try (ResultSet rs = pst.executeQuery()) {
                DefaultTableModel model = (DefaultTableModel) tblReport.getModel();
                model.setRowCount(0);
                
                while (rs.next()) {
                    model.addRow(new Object[]{
                        rs.getInt("OrderID"),
                        rs.getString("FullName"),
                        rs.getString("ServiceName"),
                        rs.getDouble("Kilo"),
                        rs.getDouble("Total"),
                        rs.getString("StatusName"),
                        rs.getString("PaymentStatusName"),
                        rs.getDate("PickupDate")
                    });
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Report Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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

        headerPanel = new javax.swing.JPanel();
        lblHeaderTitle = new javax.swing.JLabel();
        lblHeaderSub = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        mainPanel = new javax.swing.JPanel();
        filterPanel = new javax.swing.JPanel();
        lblFilter = new javax.swing.JLabel();
        cmbFilter = new javax.swing.JComboBox<>();
        btnGenerate = new javax.swing.JButton();
        btnPrint = new javax.swing.JButton();
        cardSales = new javax.swing.JPanel();
        lblSalesTitle = new javax.swing.JLabel();
        lblSalesValue = new javax.swing.JLabel();
        lblSalesSub = new javax.swing.JLabel();
        cardOrders = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        lblOrdersValue = new javax.swing.JLabel();
        lblOrdersSub = new javax.swing.JLabel();
        cardPending = new javax.swing.JPanel();
        lblPendingTitle = new javax.swing.JLabel();
        lblPendingValue = new javax.swing.JLabel();
        lblPendingSub = new javax.swing.JLabel();
        cardUnpaid = new javax.swing.JPanel();
        lblUnpaidTitle = new javax.swing.JLabel();
        lblUnpaidValue = new javax.swing.JLabel();
        lblUnpaidSub = new javax.swing.JLabel();
        bottomPanel = new javax.swing.JPanel();
        lblBottomTitle = new javax.swing.JLabel();
        lblBestService = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblReport = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LaundryTrack - Reports");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        headerPanel.setBackground(new java.awt.Color(37, 99, 235));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblHeaderTitle.setForeground(java.awt.Color.white);
        lblHeaderTitle.setText("Reports");
        headerPanel.add(lblHeaderTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 15, 250, 30));

        lblHeaderSub.setForeground(new java.awt.Color(191, 219, 254));
        lblHeaderSub.setText("Sales summary & order statistics - Admin only");
        headerPanel.add(lblHeaderSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 45, 400, 20));

        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnBack.setText("Back");
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        headerPanel.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 20, 80, 35));

        getContentPane().add(headerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 80));

        mainPanel.setBackground(new java.awt.Color(241, 245, 249));
        mainPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        filterPanel.setBackground(new java.awt.Color(255, 255, 255));
        filterPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        filterPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblFilter.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblFilter.setForeground(new java.awt.Color(15, 23, 42));
        lblFilter.setText("FILTER BY:");
        filterPanel.add(lblFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 18, 80, 25));

        cmbFilter.setBackground(new java.awt.Color(248, 250, 252));
        cmbFilter.setForeground(new java.awt.Color(15, 23, 42));
        cmbFilter.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All Time", "Today", "This Week", "This Month" }));
        filterPanel.add(cmbFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(95, 15, 180, 30));

        btnGenerate.setBackground(new java.awt.Color(37, 99, 235));
        btnGenerate.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGenerate.setForeground(java.awt.Color.white);
        btnGenerate.setText("GENERATE REPORT");
        btnGenerate.setBorderPainted(false);
        btnGenerate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerateActionPerformed(evt);
            }
        });
        filterPanel.add(btnGenerate, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 15, 180, 30));

        btnPrint.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnPrint.setForeground(new java.awt.Color(100, 116, 139));
        btnPrint.setText("Print");
        btnPrint.setBorderPainted(false);
        btnPrint.setFocusPainted(false);
        btnPrint.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPrintActionPerformed(evt);
            }
        });
        filterPanel.add(btnPrint, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 15, 80, 30));

        mainPanel.add(filterPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 15, 850, 60));

        cardSales.setBackground(new java.awt.Color(255, 255, 255));
        cardSales.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        cardSales.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblSalesTitle.setBackground(new java.awt.Color(255, 255, 255));
        lblSalesTitle.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblSalesTitle.setForeground(new java.awt.Color(100, 116, 139));
        lblSalesTitle.setText("Total Sales");
        cardSales.add(lblSalesTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 10, 150, 20));

        lblSalesValue.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblSalesValue.setForeground(new java.awt.Color(37, 99, 235));
        lblSalesValue.setText("₱5,420.00");
        cardSales.add(lblSalesValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 35, 170, 35));

        lblSalesSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblSalesSub.setForeground(java.awt.Color.gray);
        lblSalesSub.setText("From all paid orders");
        cardSales.add(lblSalesSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 75, 170, 20));

        mainPanel.add(cardSales, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 90, 200, 120));

        cardOrders.setBackground(new java.awt.Color(255, 255, 255));
        cardOrders.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        cardOrders.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        jLabel1.setForeground(java.awt.Color.gray);
        jLabel1.setText("Total Orders");
        cardOrders.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 10, 150, 20));

        lblOrdersValue.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblOrdersValue.setForeground(new java.awt.Color(15, 23, 42));
        lblOrdersValue.setText("45");
        cardOrders.add(lblOrdersValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 35, 170, 35));

        lblOrdersSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblOrdersSub.setForeground(new java.awt.Color(22, 163, 74));
        lblOrdersSub.setText("Completed: 32");
        cardOrders.add(lblOrdersSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 75, 170, 20));

        mainPanel.add(cardOrders, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 90, 200, 120));

        cardPending.setBackground(new java.awt.Color(255, 255, 255));
        cardPending.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        cardPending.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblPendingTitle.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblPendingTitle.setForeground(java.awt.Color.gray);
        lblPendingTitle.setText("Pending Orders");
        cardPending.add(lblPendingTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 10, 150, 20));

        lblPendingValue.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblPendingValue.setForeground(new java.awt.Color(234, 88, 12));
        lblPendingValue.setText(" 8");
        cardPending.add(lblPendingValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 35, 170, 35));

        lblPendingSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblPendingSub.setForeground(java.awt.Color.gray);
        lblPendingSub.setText("Need to process");
        cardPending.add(lblPendingSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 75, 170, 20));

        mainPanel.add(cardPending, new org.netbeans.lib.awtextra.AbsoluteConstraints(455, 90, 200, 120));

        cardUnpaid.setBackground(new java.awt.Color(255, 255, 255));
        cardUnpaid.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        cardUnpaid.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblUnpaidTitle.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblUnpaidTitle.setForeground(java.awt.Color.gray);
        lblUnpaidTitle.setText("Unpaid Amount");
        cardUnpaid.add(lblUnpaidTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 10, 150, 20));

        lblUnpaidValue.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblUnpaidValue.setForeground(new java.awt.Color(220, 38, 38));
        lblUnpaidValue.setText("₱1,240.00");
        cardUnpaid.add(lblUnpaidValue, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 35, 175, 35));

        lblUnpaidSub.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        lblUnpaidSub.setForeground(java.awt.Color.gray);
        lblUnpaidSub.setText("5 customers unpaid");
        cardUnpaid.add(lblUnpaidSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 75, 175, 20));

        mainPanel.add(cardUnpaid, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 90, 205, 120));

        bottomPanel.setBackground(new java.awt.Color(255, 255, 255));
        bottomPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        bottomPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblBottomTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblBottomTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblBottomTitle.setText("Sales by Service");
        bottomPanel.add(lblBottomTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 10, 250, 25));

        lblBestService.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        lblBestService.setForeground(new java.awt.Color(37, 99, 235));
        lblBestService.setText("Best Service: Wash & Dry - 20 orders");
        bottomPanel.add(lblBestService, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 38, 400, 20));

        tblReport.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Service ", "Orders", "Total Kilo", "Total Sales"
            }
        ));
        tblReport.setGridColor(new java.awt.Color(226, 232, 240));
        tblReport.setRowHeight(30);
        tblReport.setSelectionBackground(new java.awt.Color(191, 219, 254));
        jScrollPane1.setViewportView(tblReport);

        bottomPanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 65, 820, 190));

        mainPanel.add(bottomPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 225, 850, 270));

        getContentPane().add(mainPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 900, 520));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerateActionPerformed
        // TODO add your handling code here:
         String selectedFilter = cmbFilter.getSelectedItem().toString();
        loadReport(selectedFilter);
    }//GEN-LAST:event_btnGenerateActionPerformed

    private void btnPrintActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrintActionPerformed
        // TODO add your handling code here:
        try {
            boolean printed = tblReport.print();
            if (printed) {
                JOptionPane.showMessageDialog(this, "Report printed successfully!");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Print Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnPrintActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        this.dispose();
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                new Admin(loginUserId, loginUsername, 0).setVisible(true);
                return;
            }
            
            String sql = "SELECT ChangeCount FROM tblUsers WHERE UserID=?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, loginUserId);
                try (ResultSet rs = pst.executeQuery()) {
                    int cc = rs.next() ? rs.getInt(1) : 0;
                    new Admin(loginUserId, loginUsername, cc).setVisible(true);
                }
            }
        } catch (Exception e) {
            new Admin(loginUserId, loginUsername, 0).setVisible(true);
        }
    }//GEN-LAST:event_btnBackActionPerformed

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
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Report.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Report(1, "Admin").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bottomPanel;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnGenerate;
    private javax.swing.JButton btnPrint;
    private javax.swing.JPanel cardOrders;
    private javax.swing.JPanel cardPending;
    private javax.swing.JPanel cardSales;
    private javax.swing.JPanel cardUnpaid;
    private javax.swing.JComboBox<String> cmbFilter;
    private javax.swing.JPanel filterPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblBestService;
    private javax.swing.JLabel lblBottomTitle;
    private javax.swing.JLabel lblFilter;
    private javax.swing.JLabel lblHeaderSub;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblOrdersSub;
    private javax.swing.JLabel lblOrdersValue;
    private javax.swing.JLabel lblPendingSub;
    private javax.swing.JLabel lblPendingTitle;
    private javax.swing.JLabel lblPendingValue;
    private javax.swing.JLabel lblSalesSub;
    private javax.swing.JLabel lblSalesTitle;
    private javax.swing.JLabel lblSalesValue;
    private javax.swing.JLabel lblUnpaidSub;
    private javax.swing.JLabel lblUnpaidTitle;
    private javax.swing.JLabel lblUnpaidValue;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JTable tblReport;
    // End of variables declaration//GEN-END:variables
}
