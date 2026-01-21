/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system;

import voting_system.sessions.UserSession;
import javax.swing.*;
import java.awt.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class LibraryMembers extends javax.swing.JFrame {

    /**
     * Creates new form library
     */
    public LibraryMembers() {
        initComponents();
        setPageImages();
        
        VoterListPanel.removeAll();
        getVoters();
        
        CandidateListPanel.removeAll();
        getCandidates();
        
        AdminListPanel.removeAll();
        getAdmins();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jFrame2 = new javax.swing.JFrame();
        Header = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        BackBtn = new javax.swing.JButton();
        LogoLbl = new javax.swing.JLabel();
        CanListScrollPane = new javax.swing.JScrollPane();
        CandidateListPanel = new javax.swing.JPanel();
        VoterListScrollPane = new javax.swing.JScrollPane();
        VoterListPanel = new javax.swing.JPanel();
        AdminListScrollPane = new javax.swing.JScrollPane();
        AdminListPanel = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jFrame2Layout = new javax.swing.GroupLayout(jFrame2.getContentPane());
        jFrame2.getContentPane().setLayout(jFrame2Layout);
        jFrame2Layout.setHorizontalGroup(
            jFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame2Layout.setVerticalGroup(
            jFrame2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Header.setBackground(new java.awt.Color(0, 0, 102));

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("SHEVAS HOMELAND");

        BackBtn.setBackground(new java.awt.Color(0, 0, 102));
        BackBtn.setFont(new java.awt.Font("Calibri", 3, 14)); // NOI18N
        BackBtn.setForeground(new java.awt.Color(255, 255, 255));
        BackBtn.setText("Go Back");
        BackBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout HeaderLayout = new javax.swing.GroupLayout(Header);
        Header.setLayout(HeaderLayout);
        HeaderLayout.setHorizontalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(HeaderLayout.createSequentialGroup()
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addGap(37, 37, 37)
                        .addComponent(BackBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 1081, Short.MAX_VALUE))
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)))
                .addContainerGap())
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(39, 39, 39))
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(BackBtn)
                .addGap(4, 4, 4))
        );

        CanListScrollPane.setBackground(new java.awt.Color(255, 51, 51));

        CandidateListPanel.setLayout(new javax.swing.BoxLayout(CandidateListPanel, javax.swing.BoxLayout.Y_AXIS));
        CanListScrollPane.setViewportView(CandidateListPanel);

        VoterListScrollPane.setBackground(new java.awt.Color(255, 51, 51));

        VoterListPanel.setLayout(new javax.swing.BoxLayout(VoterListPanel, javax.swing.BoxLayout.Y_AXIS));
        VoterListScrollPane.setViewportView(VoterListPanel);

        AdminListScrollPane.setBackground(new java.awt.Color(255, 51, 51));

        AdminListPanel.setLayout(new javax.swing.BoxLayout(AdminListPanel, javax.swing.BoxLayout.Y_AXIS));
        AdminListScrollPane.setViewportView(AdminListPanel);

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel2.setText("VOTERS");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel3.setText("CANDIDATES");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel4.setText("ADMINS");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(VoterListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(CanListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 376, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(AdminListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addGap(1, 1, 1)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(VoterListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CanListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AdminListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void setPageImages(){
        //set logo.
        ImageIcon LogoIcon = new ImageIcon(getClass().getResource("images/the_eagle_logo.png"));
        Image LogoImg = LogoIcon.getImage();
        Image Logo_scaledImg = LogoImg.getScaledInstance(LogoLbl.getWidth(), LogoLbl.getHeight(), Image.SCALE_SMOOTH);
        LogoLbl.setIcon(new ImageIcon(Logo_scaledImg));
    }
    
    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        HomeAdmin log = new HomeAdmin();
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void getVoters(){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "SELECT * FROM `voters` WHERE badge = \"user\" ORDER by voterName";
            String ID, Name;
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                ID = rs.getString("voterID").toUpperCase();
                Name = rs.getString("voterName").toUpperCase();
                
                //Generate the candidate panel.
                generateVoterList(ID, Name, false);
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "LOAD VOTERS ERROR", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void getAdmins(){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "SELECT * FROM `voters` WHERE badge = \"admin\" ORDER by voterName";
            String ID, Name;
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                ID = rs.getString("voterID").toUpperCase();
                Name = rs.getString("voterName").toUpperCase();
                
                //Generate the candidate panel.
                generateVoterList(ID, Name, true);
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "LOAD VOTERS ERROR", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void generateVoterList(String ID, String name, boolean isAdmin){
        //Create new list panel.
        JPanel individualPanel = new JPanel();
        individualPanel.setPreferredSize(new Dimension(250, 95));
        individualPanel.setLayout(new BoxLayout(individualPanel, BoxLayout.X_AXIS));
        
        JLabel IDLbl = new JLabel("<HTML><div style='margin: 10px'>" + ID + "</div></HTML>");
        
        JPanel subCaseBtn = new JPanel();
        //subCaseBtn.setPreferredSize(new Dimension(0, 100));
        JLabel NameLbl = new JLabel("<HTML><div style='margin: 10px; margin-left: 10px;'>" + name + "</div></HTML>");
        //NameLbl.setPreferredSize(new Dimension(0, 70));
        JButton DeleteBtn = new JButton("Delete");
        JLabel AdminLbl = new JLabel("ADMIN");
        
        Font titleFont = new Font("Times New Roman", Font.PLAIN, 24);
        Font mainFont = new Font("Calibri", Font.PLAIN, 16);
        Font btnFont = new Font("Calibri", Font.BOLD, 14);
        
        Color bgColor = new Color(0, 0, 102);
        Color btnColor = new Color(255, 0, 0);
        Color textColor = new Color(255, 255, 255);
        Color adminColor = new Color(245,227,49);
        
        individualPanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 1));
        individualPanel.setBackground(bgColor);
        
        subCaseBtn.setLayout(new BoxLayout(subCaseBtn, BoxLayout.Y_AXIS));
        
        IDLbl.setForeground(textColor);
        IDLbl.setFont(mainFont);
        NameLbl.setForeground(textColor);
        NameLbl.setFont(titleFont);
        DeleteBtn.setBackground(btnColor);
        DeleteBtn.setForeground(textColor);
        DeleteBtn.setFont(btnFont);
        AdminLbl.setForeground(adminColor);
        AdminLbl.setFont(btnFont);
        
        //Set The Delete buttons eventListener.
        DeleteBtn.addActionListener(e -> {
            deleteBtnListener(ID, true);
        });
        
        //Group components.
        subCaseBtn.add(DeleteBtn);
        
        if(isAdmin){
            //Add to voters panel
            individualPanel.add(IDLbl);
            individualPanel.add(NameLbl);
            individualPanel.add(AdminLbl);

            //Add to panel List
            AdminListPanel.add(individualPanel);

            //Reload Panel.
            AdminListPanel.revalidate();
            AdminListPanel.repaint();
        }else{
            //Add to voters panel
            individualPanel.add(IDLbl);
            individualPanel.add(NameLbl);
            individualPanel.add(subCaseBtn);

            //Add to panel List
            VoterListPanel.add(individualPanel);

            //Reload Panel.
            VoterListPanel.revalidate();
            VoterListPanel.repaint();
        }
        
    }
    
    private void getCandidates(){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "SELECT * FROM candidates ORDER BY canName";
            String canID, voterID, Name, Desc, picURL;
            byte[] picBytes;
            PreparedStatement pst = conn.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                canID = rs.getString("canID");
                voterID = UserSession.getUserID();
                Name = rs.getString("canName").toUpperCase();
                String desc = rs.getString("Description");
                Desc = (desc != null && !desc.isEmpty()) ? desc : "Hi. Vote me please"; 
                picURL = rs.getString("canPhoto");
                picBytes = rs.getBytes("canPhoto");
                
                //Generate the candidate panel.
                generateCandidateList(canID, voterID, Name, Desc, picBytes);
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "LOAD CANDIDATES ERROR", JOptionPane.WARNING_MESSAGE);
        }
    }
    
    private void generateCandidateList(String CanID, String VoterID, String name, String description, byte[] PicBytes){
        //Create new list panel.
        JPanel candidatePanel = new JPanel();
        candidatePanel.setPreferredSize(new Dimension(250, 95));
        candidatePanel.setLayout(new BoxLayout(candidatePanel, BoxLayout.X_AXIS));
        
        JLabel picLbl = new JLabel();
        picLbl.setBounds(0, 0, 80, 80);
        
        //Set Picture.
        if(PicBytes != null){
            //ImageIcon icon = new ImageIcon(getClass().getResource(PicBytes));
            ImageIcon icon = new ImageIcon(PicBytes);
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(picLbl.getWidth(), picLbl.getHeight(), Image.SCALE_SMOOTH);
            picLbl.setIcon(new ImageIcon(scaledImg));
        }else{
            ImageIcon icon = new ImageIcon(getClass().getResource("images/Lens.jpg"));
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(picLbl.getWidth(), picLbl.getHeight(), Image.SCALE_SMOOTH);
            picLbl.setIcon(new ImageIcon(scaledImg));
        }
        
        
        JPanel subCaseBtn = new JPanel();
        //subCaseBtn.setPreferredSize(new Dimension(0, 100));
        JLabel NameLbl = new JLabel("<HTML><div style='margin: 10px; margin-left: 10px;'>" + name + "</div></HTML>");
        //NameLbl.setPreferredSize(new Dimension(0, 70));
        JButton DeleteBtn = new JButton("Delete");
        
        Font titleFont = new Font("Times New Roman", Font.PLAIN, 24);
        Font mainFont = new Font("Calibri", Font.PLAIN, 14);
        Font btnFont = new Font("Calibri", Font.BOLD, 14);
        
        Color bgColor = new Color(0, 0, 102);
        Color btnColor = new Color(255, 0, 0);
        Color textColor = new Color(255, 255, 255);
        
        candidatePanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 1));
        candidatePanel.setBackground(bgColor);
        
        subCaseBtn.setLayout(new BoxLayout(subCaseBtn, BoxLayout.Y_AXIS));
        
        NameLbl.setForeground(textColor);
        NameLbl.setFont(titleFont);
        DeleteBtn.setBackground(btnColor);
        DeleteBtn.setForeground(textColor);
        DeleteBtn.setFont(btnFont);
        
        //Set The Delete buttons eventListener.
        DeleteBtn.addActionListener(e -> {
            deleteBtnListener(CanID, false);
        });
        
        //Group components.
        subCaseBtn.add(DeleteBtn);
        
        //Add to candidate panel
        candidatePanel.add(picLbl);
        candidatePanel.add(NameLbl);
        candidatePanel.add(subCaseBtn);
        
        //Add to panel List
        CandidateListPanel.add(candidatePanel);
        
        //Reload Panel.
        CandidateListPanel.revalidate();
        CandidateListPanel.repaint();
    }
    
    private void deleteBtnListener(String ID, boolean isVoter){
        try(Connection conn = dbConnect.getConnection()){
            if(isVoter){
                String sql = "DELETE FROM voters WHERE voterID = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, ID);
                int rows = pst.executeUpdate();
                if(rows > 0){
                    JOptionPane.showMessageDialog(this, "Deleted Successfully");
                    VoterListPanel.removeAll();
                    getVoters();
                }else{
                    JOptionPane.showMessageDialog(this, "Deletion Failed", "ERROR", JOptionPane.WARNING_MESSAGE);
                }
                return; 
            }else{
                String sql = "DELETE FROM candidates WHERE canID = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, ID);
                int rows = pst.executeUpdate();
                if(rows > 0){
                    JOptionPane.showMessageDialog(this, "Deleted Successfully");
                    CandidateListPanel.removeAll();
                    getCandidates();
                }else{
                    JOptionPane.showMessageDialog(this, "Deletion Failed", "ERROR", JOptionPane.WARNING_MESSAGE);
                }
                return;  
            }
            
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "Deletetion ERROR", JOptionPane.WARNING_MESSAGE);
        }
        
    }
    
    
    //Main Method.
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
            java.util.logging.Logger.getLogger(LibraryMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LibraryMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LibraryMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LibraryMembers.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LibraryMembers().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AdminListPanel;
    private javax.swing.JScrollPane AdminListScrollPane;
    private javax.swing.JButton BackBtn;
    private javax.swing.JScrollPane CanListScrollPane;
    private javax.swing.JPanel CandidateListPanel;
    private javax.swing.JPanel Header;
    private javax.swing.JLabel LogoLbl;
    private javax.swing.JPanel VoterListPanel;
    private javax.swing.JScrollPane VoterListScrollPane;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JFrame jFrame2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
