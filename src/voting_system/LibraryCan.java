/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system;

import voting_system.sessions.*;
import voting_system.BaseClasses.*;
import javax.swing.*;
import java.awt.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class LibraryCan extends javax.swing.JFrame {

    /**
     * Creates new form library
     */
    public LibraryCan() {
        initComponents();
        setPageImages();
        
        CandidateListPanel.removeAll();
        getCandidates();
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
        ListScrollPane = new javax.swing.JScrollPane();
        CandidateListPanel = new javax.swing.JPanel();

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

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addComponent(BackBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 1043, Short.MAX_VALUE))
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(50, 50, 50))))
        );
        HeaderLayout.setVerticalGroup(
            HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, HeaderLayout.createSequentialGroup()
                .addGroup(HeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addContainerGap(20, Short.MAX_VALUE)
                        .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(HeaderLayout.createSequentialGroup()
                        .addGap(64, 64, 64)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(BackBtn)
                .addGap(4, 4, 4))
        );

        ListScrollPane.setBackground(new java.awt.Color(255, 51, 51));

        CandidateListPanel.setLayout(new javax.swing.BoxLayout(CandidateListPanel, javax.swing.BoxLayout.Y_AXIS));
        ListScrollPane.setViewportView(CandidateListPanel);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(ListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 1022, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(ListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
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
        if(AdminSession.isAdmin){
            new HomeAdmin().setVisible(true);
            this.dispose();
            return;
        }
        HomeVoter log = new HomeVoter();
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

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
        candidatePanel.setPreferredSize(new Dimension(250, 100));
        candidatePanel.setLayout(new GridBagLayout());
        GridBagConstraints gridBC = new GridBagConstraints();
        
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
            ImageIcon icon = new ImageIcon(getClass().getResource("sample.png"));
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(picLbl.getWidth(), picLbl.getHeight(), Image.SCALE_SMOOTH);
            picLbl.setIcon(new ImageIcon(scaledImg));
        }
        
        
        JPanel subCase = new JPanel();
        subCase.setPreferredSize(new Dimension(0, 100));
        JPanel subCaseBtn = new JPanel();
        subCaseBtn.setPreferredSize(new Dimension(0, 100));
        JLabel NameLbl = new JLabel("<HTML><div style='margin: 10px; margin-left: 50px;'>" + name + "</div></HTML>");
        JLabel DescLbl = new JLabel("<HTML><div style='margin-bottom: 5px; margin-left: 50px;colol: red;'>" + description + "</div></HTML>");
        //DescLbl.setText(description);
        DescLbl.setPreferredSize(new Dimension(5, 20));
        JButton voteBtn = new JButton("Vote");
        
        Font titleFont = new Font("Times New Roman", Font.PLAIN, 24);
        Font mainFont = new Font("Calibri", Font.PLAIN, 14);
        Font btnFont = new Font("Calibri", Font.BOLD, 14);
        
        Color bgColor = new Color(0, 0, 102);
        Color btnColor = new Color(0, 0, 102);
        Color textColor = new Color(255, 255, 255);
        
        candidatePanel.setBorder(BorderFactory.createLineBorder(Color.BLUE, 1));
        candidatePanel.setBackground(bgColor);
        
        subCase.setLayout(new BoxLayout(subCase, BoxLayout.Y_AXIS));
        subCaseBtn.setLayout(new BoxLayout(subCaseBtn, BoxLayout.Y_AXIS));
        
        //subCase.setForeground(bgColor);
        NameLbl.setForeground(bgColor);
        //NameLbl.setBackground(bgColor);
        NameLbl.setFont(titleFont);
        DescLbl.setForeground(bgColor);
        DescLbl.setFont(mainFont);
        voteBtn.setBackground(btnColor);
        voteBtn.setForeground(new Color(0, 200, 102));
        voteBtn.setFont(btnFont);
        
        //Set The vote buttons eventListener.
        voteBtn.addActionListener(e -> {
            voteBtnListener(voteBtn, VoterID, CanID);
        });
        
        //Group components.
        subCase.add(NameLbl);
        subCase.add(DescLbl);
        
        subCaseBtn.add(voteBtn);
        
        //Add to candidate panel, precising the weight and dimensions.
        gridBC.gridx = 0;
        gridBC.gridy = 0;
        gridBC.weightx = 0.20; //Sets proportional weight to 10%.
        gridBC.fill = GridBagConstraints.BOTH; //Ensures that components fill the cell.
        gridBC.anchor = GridBagConstraints.WEST; //Anchors components to the left.
        candidatePanel.add(picLbl, gridBC);
        
        gridBC.gridx = 1;
        gridBC.weightx = 0.60; //Sets proportional weight to 70%.
        gridBC.anchor = GridBagConstraints.CENTER; //Anchors components to the center.
        candidatePanel.add(subCase, gridBC);
        
        gridBC.gridx = 2;
        gridBC.weightx = 0.10; //Sets proportional weight to 10%.
        gridBC.anchor = GridBagConstraints.EAST; //Anchors components to the right.
        candidatePanel.add(subCaseBtn, gridBC);
        
        //Add to panel List
        CandidateListPanel.add(candidatePanel);
        
        //Reload Panel.
        CandidateListPanel.revalidate();
        CandidateListPanel.repaint();
    }
    
    private void voteBtnListener(JButton voteBtn, String voterID, String canID){
        
        if(voterID.equals("")){
            voterID = AdminSession.getAdminID();
        }
        //System.out.println(hasVoted());
        try(Connection conn = dbConnect.getConnection()){
            if(voteBtn.getText().equals("Undo")){
                
                String sql = "DELETE FROM votes WHERE voterID = ?";
                PreparedStatement pst = conn.prepareStatement(sql);
                pst.setString(1, voterID);
                int rows = pst.executeUpdate();
                if(rows > 0){
                    voterClass.undoHasVoted(voterID);
                    
                    JOptionPane.showMessageDialog(this, "Undone Vote");
                    voteBtn.setText("Vote");
                }
                return;  
            }
            String sql = "SELECT * FROM votes WHERE voterID = ?";
            PreparedStatement pst = conn.prepareStatement(sql);  
           /* pst.setString(1, voterID);

            ResultSet rs = pst.executeQuery();
            if(rs.next()){
                JOptionPane.showMessageDialog(this, "You already voted. Sorry you can't vote again", "ALREADY VOTED", JOptionPane.WARNING_MESSAGE);
                return;
            }*/
            
            if(voterClass.hasVoted()){
                JOptionPane.showMessageDialog(this, "You already voted. Sorry you can't vote again", "ALREADY VOTED", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
          
            sql = "INSERT INTO votes(voterID, canID) VALUES (?, ?)";
            pst = conn.prepareStatement(sql);
            pst.setString(1, voterID);
            pst.setString(2, canID);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                voterClass.setHasVoted(voterID);
                
                JOptionPane.showMessageDialog(this, "Voted Successfully");
                voteBtn.setText("Undo");
                
            } else {
                JOptionPane.showMessageDialog(this, "Vote Failed. Try again.", "VOTE Error", JOptionPane.WARNING_MESSAGE);
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "VOTE ATTEMPT ERROR", JOptionPane.WARNING_MESSAGE);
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
            java.util.logging.Logger.getLogger(LibraryCan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(LibraryCan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(LibraryCan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(LibraryCan.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LibraryCan().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackBtn;
    private javax.swing.JPanel CandidateListPanel;
    private javax.swing.JPanel Header;
    private javax.swing.JScrollPane ListScrollPane;
    private javax.swing.JLabel LogoLbl;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JFrame jFrame2;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
