/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package voting_system;

import java.awt.Image;
import javax.swing.ImageIcon;
import voting_system.sessions.*;

/**
 *
 * @author SOP
 */
public class HomeAdmin extends javax.swing.JFrame {
    
    public HomeAdmin() {
        initComponents();
        setPageImages();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        LogOutBtn = new javax.swing.JButton();
        LogoLbl = new javax.swing.JLabel();
        ProfileBtn = new javax.swing.JButton();
        VoteBtn = new javax.swing.JButton();
        ViewResultsBtn = new javax.swing.JButton();
        RegisterCandidateBtn = new javax.swing.JButton();
        ViewDashboardsBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(0, 0, 102));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 102)));

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("SHEVAS HOMELAND");

        jPanel2.setBackground(new java.awt.Color(0, 51, 204));

        LogOutBtn.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N
        LogOutBtn.setText("LOGOUT");
        LogOutBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LogOutBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LogOutBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(36, Short.MAX_VALUE)
                .addComponent(LogOutBtn)
                .addGap(31, 31, 31))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel4)
                .addGap(46, 46, 46))
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(LogoLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(1, 1, 1)))
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        ProfileBtn.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        ProfileBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ProfileBtnActionPerformed(evt);
            }
        });

        VoteBtn.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        VoteBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                VoteBtnActionPerformed(evt);
            }
        });

        ViewResultsBtn.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        ViewResultsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewResultsBtnActionPerformed(evt);
            }
        });

        RegisterCandidateBtn.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        RegisterCandidateBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RegisterCandidateBtnActionPerformed(evt);
            }
        });

        ViewDashboardsBtn.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        ViewDashboardsBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewDashboardsBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(110, 110, 110)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(VoteBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addComponent(RegisterCandidateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ViewDashboardsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(ViewResultsBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(161, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ProfileBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ViewDashboardsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 98, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(ViewResultsBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(89, 89, 89))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(VoteBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(83, 83, 83))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(151, 151, 151)
                        .addComponent(RegisterCandidateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void setPageImages(){
        //Set Logo.
        ImageIcon LogoIcon = new ImageIcon(getClass().getResource("images/the_eagle_logo.png"));
        Image LogoImg = LogoIcon.getImage();
        Image Logo_scaledImg = LogoImg.getScaledInstance(LogoLbl.getWidth(), LogoLbl.getHeight(), Image.SCALE_SMOOTH);
        LogoLbl.setIcon(new ImageIcon(Logo_scaledImg));
        
        //set Profile btn image.
        ImageIcon ProfileIcon = new ImageIcon(getClass().getResource("images/profile.png"));
        Image ProfileImg = ProfileIcon.getImage();
        Image Profile_scaledImg = ProfileImg.getScaledInstance(ProfileBtn.getWidth()-20, ProfileBtn.getHeight()-20, Image.SCALE_SMOOTH);
        ProfileBtn.setIcon(new ImageIcon(Profile_scaledImg));
        
        
        //set dashboard btn image.
        ImageIcon icon = new ImageIcon(getClass().getResource("images/dashboard.png"));
        Image img = icon.getImage();
        Image scaledImg = img.getScaledInstance(ViewDashboardsBtn.getWidth()-20, ViewDashboardsBtn.getHeight()-20, Image.SCALE_SMOOTH);
        ViewDashboardsBtn.setIcon(new ImageIcon(scaledImg));
        
        //set register candidates btn image.
        icon = new ImageIcon(getClass().getResource("images/reg_candidate.png"));
        img = icon.getImage();
        scaledImg = img.getScaledInstance(RegisterCandidateBtn.getWidth()-20, RegisterCandidateBtn.getHeight()-20, Image.SCALE_SMOOTH);
        RegisterCandidateBtn.setIcon(new ImageIcon(scaledImg));
        
        //set vote btn img.
        icon = new ImageIcon(getClass().getResource("images/vote.png"));
        img = icon.getImage();
        scaledImg = img.getScaledInstance(VoteBtn.getWidth()-20, VoteBtn.getHeight()-20, Image.SCALE_SMOOTH);
        VoteBtn.setIcon(new ImageIcon(scaledImg));
        
        //set view results btn image.
        icon = new ImageIcon(getClass().getResource("images/results.png"));
        img = icon.getImage();
        scaledImg = img.getScaledInstance(ViewResultsBtn.getWidth()-20, ViewResultsBtn.getHeight()-20, Image.SCALE_SMOOTH);
        ViewResultsBtn.setIcon(new ImageIcon(scaledImg));
    }
    
    private void LogOutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogOutBtnActionPerformed
        Index log =  new Index();
        log.setVisible(true);
        AdminSession.clearAdminInfo();
        CanSession.clearCanInfo();
        UserSession.clearUserInfo();
        this.dispose();
    }//GEN-LAST:event_LogOutBtnActionPerformed

    private void ProfileBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ProfileBtnActionPerformed
        ProfileAdmin log = new ProfileAdmin();
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ProfileBtnActionPerformed

    private void VoteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VoteBtnActionPerformed
        new LibraryCan().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_VoteBtnActionPerformed

    private void ViewResultsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewResultsBtnActionPerformed
        new VoteResults().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ViewResultsBtnActionPerformed

    private void RegisterCandidateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RegisterCandidateBtnActionPerformed
        new RegisterCandidate().setVisible(true);
    }//GEN-LAST:event_RegisterCandidateBtnActionPerformed

    private void ViewDashboardsBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewDashboardsBtnActionPerformed
        new LibraryMembers().setVisible(true);
        this.dispose();
    }//GEN-LAST:event_ViewDashboardsBtnActionPerformed
    
    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new HomeAdmin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton LogOutBtn;
    private javax.swing.JLabel LogoLbl;
    private javax.swing.JButton ProfileBtn;
    private javax.swing.JButton RegisterCandidateBtn;
    private javax.swing.JButton ViewDashboardsBtn;
    private javax.swing.JButton ViewResultsBtn;
    private javax.swing.JButton VoteBtn;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    // End of variables declaration//GEN-END:variables
}
