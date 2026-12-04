import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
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
public class Order extends javax.swing.JFrame {
    int loginUserId;
    String loginUsername;
    int selectedOrderId = -1;

    /**
     * Creates new form Order
     */
    public Order(int userId, String username) {
        initComponents();
        this.loginUserId = userId;
        this.loginUsername = username;
        setupCombos();
        loadCustomersToCombo();
        loadOrders();
    }
    
    public Order() {
        initComponents();
        setupCombos();
        loadCustomersToCombo();
        loadOrders();
    }
    
    private void setupCombos() {
        Connection conn = DBConnection.getConnection(); 
        if (conn == null) return;

        try {
            // Services
            cmbService.removeAllItems();
            try (PreparedStatement pst = conn.prepareStatement("SELECT ServiceName FROM tblServices");
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) cmbService.addItem(rs.getString("ServiceName"));
            }

            // Status
            cmbStatus.removeAllItems();
            cmbFilterStatus.removeAllItems();
            cmbFilterStatus.addItem("All");
            try (PreparedStatement pst = conn.prepareStatement("SELECT StatusName FROM tblStatus");
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    String status = rs.getString("StatusName");
                    cmbStatus.addItem(status);
                    cmbFilterStatus.addItem(status);
                }
            }

            // Payment
            cmbPayment.removeAllItems();
            try (PreparedStatement pst = conn.prepareStatement("SELECT PaymentStatusName FROM tblPaymentStatus");
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) cmbPayment.addItem(rs.getString("PaymentStatusName"));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Combo Setup Error: " + e.getMessage());
        }
    }

   //Load Customer
       private void loadCustomersToCombo() {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;
        
        try {
            cmbCustomer.removeAllItems();
            try (PreparedStatement pst = conn.prepareStatement("SELECT CustomerID, FullName FROM tblCustomers ORDER BY FullName");
                 ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    cmbCustomer.addItem(rs.getInt("CustomerID") + " - " + rs.getString("FullName"));
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Customer Load Error: " + e.getMessage());
        }
    }
    
   //Loading Order of Customer
    private void loadOrders() {
        Connection conn = DBConnection.getConnection();
        if (conn == null) return;

        String sql = "SELECT o.OrderID, c.FullName, s.ServiceName, o.Kilo, " +
                     "(o.Kilo * s.PricePerKilo) AS Total, st.StatusName, ps.PaymentStatusName, o.PickupDate " +
                     "FROM tblOrders o " +
                     "INNER JOIN tblCustomers c ON o.CustomerID = c.CustomerID " +
                     "INNER JOIN tblServices s ON o.ServiceID = s.ServiceID " +
                     "INNER JOIN tblStatus st ON o.StatusID = st.StatusID " +
                     "INNER JOIN tblPaymentStatus ps ON o.PaymentStatusID = ps.PaymentStatusID " +
                     "ORDER BY o.OrderID DESC";
                     
        try {
            DefaultTableModel model = (DefaultTableModel) tblOrders.getModel();
            model.setRowCount(0);
            
            try (PreparedStatement pst = conn.prepareStatement(sql);
                 ResultSet rs = pst.executeQuery()) {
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
            JOptionPane.showMessageDialog(this, "Load Error: " + e.getMessage());
        }
    }
    
    //Compute Total
    private void updateTotal() {
        if (cmbService.getSelectedItem() == null) return;
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement("SELECT PricePerKilo FROM tblServices WHERE ServiceName=?")) {
            
            if (conn == null) return;
            pst.setString(1, cmbService.getSelectedItem().toString());
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    double price = rs.getDouble("PricePerKilo");
                    try {
                        double kilo = Double.parseDouble(txtKilo.getText().trim());
                        double total = kilo * price;
                        lblTotal.setText("₱" + String.format("%.2f", total)); // Nilalagay sa JLabel
                    } catch (NumberFormatException e) {
                        lblTotal.setText("₱0.00");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Error computing total: " + e.getMessage());
        }
    }
    
    //Clear
    private void clearFields() {
        txtKilo.setText("");
        lblTotal.setText("₱0.00");
        if (cmbStatus.getItemCount() > 0) cmbStatus.setSelectedIndex(0);
        if (cmbPayment.getItemCount() > 0) cmbPayment.setSelectedIndex(0);
        datePickup.setDate(null);
        selectedOrderId = -1;
        tblOrders.clearSelection();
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
        jPanel1 = new javax.swing.JPanel();
        formPanel = new javax.swing.JPanel();
        lblFormTitle = new javax.swing.JLabel();
        lblCustomer = new javax.swing.JLabel();
        cmbCustomer = new javax.swing.JComboBox<>();
        lblService = new javax.swing.JLabel();
        cmbService = new javax.swing.JComboBox<>();
        lblKilo = new javax.swing.JLabel();
        txtKilo = new javax.swing.JTextField();
        lblTotalLabel = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblStatus = new javax.swing.JLabel();
        cmbStatus = new javax.swing.JComboBox<>();
        lblPayment = new javax.swing.JLabel();
        cmbPayment = new javax.swing.JComboBox<>();
        lblPickup = new javax.swing.JLabel();
        txtPickupDate = new javax.swing.JTextField();
        btnSaveOrder = new javax.swing.JButton();
        tablePanel = new javax.swing.JPanel();
        lblTableTitle = new javax.swing.JLabel();
        cmbFilterStatus = new javax.swing.JComboBox<>();
        btnFilter = new javax.swing.JButton();
        btnUpdateStatus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblOrders = new javax.swing.JTable();
        datePickup = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("LaundryTrack - Orders");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        headerPanel.setBackground(new java.awt.Color(37, 99, 235));
        headerPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblHeaderTitle.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblHeaderTitle.setForeground(new java.awt.Color(255, 255, 255));
        lblHeaderTitle.setText("Orders");
        headerPanel.add(lblHeaderTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 15, 250, 30));

        lblHeaderSub.setForeground(new java.awt.Color(191, 219, 254));
        lblHeaderSub.setText("Create new order & update status");
        headerPanel.add(lblHeaderSub, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 45, 350, 20));

        btnBack.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        btnBack.setText("Back");
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });
        headerPanel.add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 20, 80, 35));

        getContentPane().add(headerPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 950, 80));

        jPanel1.setBackground(new java.awt.Color(241, 245, 249));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        formPanel.setBackground(new java.awt.Color(255, 255, 255));
        formPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        formPanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblFormTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblFormTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblFormTitle.setText("New Order");
        formPanel.add(lblFormTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 15, 250, 25));

        lblCustomer.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblCustomer.setForeground(new java.awt.Color(15, 23, 42));
        lblCustomer.setText("CUSTOMER");
        formPanel.add(lblCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, 150, 15));

        cmbCustomer.setBackground(new java.awt.Color(248, 250, 252));
        cmbCustomer.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbCustomer.setForeground(new java.awt.Color(15, 23, 42));
        cmbCustomer.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Juan Dela Cruz", "Maria Santos", "Hev Baby", "Elvin Pagalulu" }));
        cmbCustomer.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        formPanel.add(cmbCustomer, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 68, 360, 40));

        lblService.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblService.setForeground(new java.awt.Color(15, 23, 42));
        lblService.setText("SERVICE");
        formPanel.add(lblService, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 118, 150, 15));

        cmbService.setBackground(new java.awt.Color(248, 250, 252));
        cmbService.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbService.setForeground(new java.awt.Color(15, 23, 42));
        cmbService.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Wash & Dry - ₱60/kg", "Wash", "Dry & Fold - ₱80/kg", "Dry Clean - ₱120/kg", "Iron / Press - ₱50/kg" }));
        cmbService.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        cmbService.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbServiceActionPerformed(evt);
            }
        });
        formPanel.add(cmbService, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 135, 360, 40));

        lblKilo.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblKilo.setForeground(new java.awt.Color(15, 23, 42));
        lblKilo.setText("KILO (KG)");
        formPanel.add(lblKilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 186, 150, 15));

        txtKilo.setBackground(new java.awt.Color(248, 250, 252));
        txtKilo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtKilo.setForeground(new java.awt.Color(15, 23, 42));
        txtKilo.setText("1");
        txtKilo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        txtKilo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtKiloActionPerformed(evt);
            }
        });
        formPanel.add(txtKilo, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 204, 170, 42));

        lblTotalLabel.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblTotalLabel.setForeground(new java.awt.Color(15, 23, 42));
        lblTotalLabel.setText("TOTAL");
        formPanel.add(lblTotalLabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 186, 150, 15));

        lblTotal.setBackground(new java.awt.Color(241, 245, 249));
        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTotal.setForeground(new java.awt.Color(37, 99, 235));
        lblTotal.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTotal.setText("₱60.00");
        lblTotal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        lblTotal.setOpaque(true);
        formPanel.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 204, 170, 42));

        lblStatus.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblStatus.setForeground(new java.awt.Color(15, 23, 42));
        lblStatus.setText("STATUS");
        formPanel.add(lblStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 256, 150, 15));

        cmbStatus.setBackground(new java.awt.Color(248, 250, 252));
        cmbStatus.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbStatus.setForeground(new java.awt.Color(15, 23, 42));
        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pending", "Washing", "Ready", "Completed" }));
        cmbStatus.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        cmbStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbStatusActionPerformed(evt);
            }
        });
        formPanel.add(cmbStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 274, 170, 40));

        lblPayment.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblPayment.setForeground(new java.awt.Color(15, 23, 42));
        lblPayment.setText("PAYMENT");
        formPanel.add(lblPayment, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 256, 150, 15));

        cmbPayment.setBackground(new java.awt.Color(248, 250, 252));
        cmbPayment.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        cmbPayment.setForeground(new java.awt.Color(15, 23, 42));
        cmbPayment.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Unpaid", "Paid" }));
        cmbPayment.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        formPanel.add(cmbPayment, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 274, 170, 40));

        lblPickup.setFont(new java.awt.Font("Segoe UI", 1, 11)); // NOI18N
        lblPickup.setForeground(new java.awt.Color(15, 23, 42));
        lblPickup.setText("PICKUP DATE");
        formPanel.add(lblPickup, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 324, 150, 15));

        txtPickupDate.setBackground(new java.awt.Color(248, 250, 252));
        txtPickupDate.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        txtPickupDate.setForeground(new java.awt.Color(15, 23, 42));
        txtPickupDate.setText("2026-11-25");
        txtPickupDate.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(203, 213, 225)));
        formPanel.add(txtPickupDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 342, 360, 40));

        btnSaveOrder.setBackground(new java.awt.Color(22, 163, 74));
        btnSaveOrder.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnSaveOrder.setForeground(new java.awt.Color(255, 255, 255));
        btnSaveOrder.setText("SAVE ORDER");
        btnSaveOrder.setBorderPainted(false);
        btnSaveOrder.setFocusPainted(false);
        btnSaveOrder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveOrderActionPerformed(evt);
            }
        });
        formPanel.add(btnSaveOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 400, 360, 48));

        jPanel1.add(formPanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(25, 20, 400, 480));

        tablePanel.setBackground(new java.awt.Color(255, 255, 255));
        tablePanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(226, 232, 240)));
        tablePanel.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTableTitle.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblTableTitle.setForeground(new java.awt.Color(15, 23, 42));
        lblTableTitle.setText("Order List");
        tablePanel.add(lblTableTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 15, 200, 25));

        cmbFilterStatus.setBackground(new java.awt.Color(248, 250, 252));
        cmbFilterStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "All", "Pending", "Washing", "Ready", "Completed" }));
        tablePanel.add(cmbFilterStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 50, 180, 30));

        btnFilter.setBackground(new java.awt.Color(37, 99, 235));
        btnFilter.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnFilter.setForeground(java.awt.Color.white);
        btnFilter.setText("Filter");
        btnFilter.setBorderPainted(false);
        btnFilter.setFocusPainted(false);
        tablePanel.add(btnFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(205, 50, 80, 30));

        btnUpdateStatus.setBackground(new java.awt.Color(234, 88, 12));
        btnUpdateStatus.setForeground(java.awt.Color.white);
        btnUpdateStatus.setText("Update Status");
        btnUpdateStatus.setBorderPainted(false);
        btnUpdateStatus.setFocusPainted(false);
        btnUpdateStatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateStatusActionPerformed(evt);
            }
        });
        tablePanel.add(btnUpdateStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(295, 50, 165, 30));

        tblOrders.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "OrderID", "Customer", "Service", "Kilo", "Total", "Status", "Payment", "Pickup"
            }
        ));
        tblOrders.setGridColor(new java.awt.Color(226, 232, 240));
        tblOrders.setRowHeight(30);
        tblOrders.setSelectionBackground(new java.awt.Color(191, 219, 254));
        tblOrders.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblOrdersMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblOrders);

        tablePanel.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 450, 370));

        datePickup.setBackground(new java.awt.Color(241, 245, 249));
        tablePanel.add(datePickup, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 10, 160, 30));

        jPanel1.add(tablePanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(445, 20, 480, 480));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 80, 950, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cmbServiceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbServiceActionPerformed
        // TODO add your handling code here:
        updateTotal();
    }//GEN-LAST:event_cmbServiceActionPerformed

    private void txtKiloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtKiloActionPerformed
        // TODO add your handling code here:
        updateTotal();
    }//GEN-LAST:event_txtKiloActionPerformed

    private void btnSaveOrderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveOrderActionPerformed
        // TODO add your handling code here:
        if (cmbCustomer.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "No customer yet. Add customer first.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) return;

            // Get IDs
            int customerId = Integer.parseInt(cmbCustomer.getSelectedItem().toString().split(" - ")[0]);
            double kilo = Double.parseDouble(txtKilo.getText().trim());
            Date pickup = datePickup.getDate();

            if (kilo <= 0) {
                JOptionPane.showMessageDialog(this, "Kilo must be greater than 0.");
                return;
            }
            if (pickup == null) {
                JOptionPane.showMessageDialog(this, "Select Pickup Date.");
                return;
            }

            // Kunin ang Service ID
            int serviceId = 0;
            try (PreparedStatement pstS = conn.prepareStatement("SELECT ServiceID FROM tblServices WHERE ServiceName=?")) {
                pstS.setString(1, cmbService.getSelectedItem().toString());
                try (ResultSet rs = pstS.executeQuery()) { if (rs.next()) serviceId = rs.getInt(1); }
            }

            // Kunin ang Status ID
            int statusId = 0;
            try (PreparedStatement pstSt = conn.prepareStatement("SELECT StatusID FROM tblStatus WHERE StatusName=?")) {
                pstSt.setString(1, cmbStatus.getSelectedItem().toString());
                try (ResultSet rs = pstSt.executeQuery()) { if (rs.next()) statusId = rs.getInt(1); }
            }

            // Kunin ang Payment ID
            int paymentId = 0;
            try (PreparedStatement pstP = conn.prepareStatement("SELECT PaymentStatusID FROM tblPaymentStatus WHERE PaymentStatusName=?")) {
                pstP.setString(1, cmbPayment.getSelectedItem().toString());
                try (ResultSet rs = pstP.executeQuery()) { if (rs.next()) paymentId = rs.getInt(1); }
            }

            // INSERT
            String sql = "INSERT INTO tblOrders (CustomerID, ServiceID, Kilo, StatusID, PaymentStatusID, PickupDate, OrderDate) VALUES (?, ?, ?, ?, ?, ?, Date())";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, customerId);
                pst.setInt(2, serviceId);
                pst.setDouble(3, kilo);
                pst.setInt(4, statusId);
                pst.setInt(5, paymentId);
                pst.setDate(6, new java.sql.Date(pickup.getTime()));
                pst.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Order added successfully!");
            clearFields();
            loadOrders();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Kilo must be a valid number.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Add Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSaveOrderActionPerformed

    private void btnUpdateStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateStatusActionPerformed
        // TODO add your handling code here:
         if (selectedOrderId == -1) {
            JOptionPane.showMessageDialog(this, "Select an order from the table first.");
            return;
        }
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) return;

            // Kunin Status ID
            int statusId = 0;
            try (PreparedStatement pstSt = conn.prepareStatement("SELECT StatusID FROM tblStatus WHERE StatusName=?")) {
                pstSt.setString(1, cmbStatus.getSelectedItem().toString());
                try (ResultSet rs = pstSt.executeQuery()) { if (rs.next()) statusId = rs.getInt(1); }
            }

            // Kunin Payment ID
            int paymentId = 0;
            try (PreparedStatement pstP = conn.prepareStatement("SELECT PaymentStatusID FROM tblPaymentStatus WHERE PaymentStatusName=?")) {
                pstP.setString(1, cmbPayment.getSelectedItem().toString());
                try (ResultSet rs = pstP.executeQuery()) { if (rs.next()) paymentId = rs.getInt(1); }
            }

            // Update Table
            String sql = "UPDATE tblOrders SET StatusID=?, PaymentStatusID=? WHERE OrderID=?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, statusId);
                pst.setInt(2, paymentId);
                pst.setInt(3, selectedOrderId);
                pst.executeUpdate();
            }

            JOptionPane.showMessageDialog(this, "Order status updated!");
            clearFields();
            loadOrders();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Update Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateStatusActionPerformed

    private void tblOrdersMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblOrdersMouseClicked
        // TODO add your handling code here:
        int row = tblOrders.getSelectedRow();
        if (row >= 0) {
            selectedOrderId = Integer.parseInt(tblOrders.getValueAt(row, 0).toString());
            
            // Customer
            String custName = tblOrders.getValueAt(row, 1).toString();
            for (int i = 0; i < cmbCustomer.getItemCount(); i++) {
                if (cmbCustomer.getItemAt(i).contains(custName)) {
                    cmbCustomer.setSelectedIndex(i);
                    break;
                }
            }
            
            // Service, Kilo, Status, Payment
            cmbService.setSelectedItem(tblOrders.getValueAt(row, 2).toString());
            txtKilo.setText(tblOrders.getValueAt(row, 3).toString());
            cmbStatus.setSelectedItem(tblOrders.getValueAt(row, 5).toString());
            cmbPayment.setSelectedItem(tblOrders.getValueAt(row, 6).toString());
            
            // Date
            if (tblOrders.getValueAt(row, 7) != null) {
                datePickup.setDate((Date) tblOrders.getValueAt(row, 7));
            }
            updateTotal(); 
        }
    }//GEN-LAST:event_tblOrdersMouseClicked

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
           this.dispose();
        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) return;
            String sql = "SELECT Role, ChangeCount FROM tblUsers WHERE UserID=?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, loginUserId);
                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next()) {
                        String role = rs.getString("Role");
                        if (role.equalsIgnoreCase("Admin")) {
                            new Admin(loginUserId, loginUsername, rs.getInt("ChangeCount")).setVisible(true);
                        } else {
                            new Employee(loginUserId, loginUsername).setVisible(true);
                        }
                    }
                }
            }
        } catch (Exception e) {
            new LOGIN().setVisible(true);
        }
    }//GEN-LAST:event_btnBackActionPerformed

    private void cmbStatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbStatusActionPerformed
        // TODO add your handling code here:
        setupCombos();
    }//GEN-LAST:event_cmbStatusActionPerformed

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
            java.util.logging.Logger.getLogger(Order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Order.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Order().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnFilter;
    private javax.swing.JButton btnSaveOrder;
    private javax.swing.JButton btnUpdateStatus;
    private javax.swing.JComboBox<String> cmbCustomer;
    private javax.swing.JComboBox<String> cmbFilterStatus;
    private javax.swing.JComboBox<String> cmbPayment;
    private javax.swing.JComboBox<String> cmbService;
    private javax.swing.JComboBox<String> cmbStatus;
    private com.toedter.calendar.JDateChooser datePickup;
    private javax.swing.JPanel formPanel;
    private javax.swing.JPanel headerPanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCustomer;
    private javax.swing.JLabel lblFormTitle;
    private javax.swing.JLabel lblHeaderSub;
    private javax.swing.JLabel lblHeaderTitle;
    private javax.swing.JLabel lblKilo;
    private javax.swing.JLabel lblPayment;
    private javax.swing.JLabel lblPickup;
    private javax.swing.JLabel lblService;
    private javax.swing.JLabel lblStatus;
    private javax.swing.JLabel lblTableTitle;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalLabel;
    private javax.swing.JPanel tablePanel;
    private javax.swing.JTable tblOrders;
    private javax.swing.JTextField txtKilo;
    private javax.swing.JTextField txtPickupDate;
    // End of variables declaration//GEN-END:variables
}
