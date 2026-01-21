
package voting_system;

import voting_system.sessions.CanSession;
import java.awt.*;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ProfileCandidate extends javax.swing.JFrame {
    private File selectedFile;
    private FileInputStream fis;
    
    public ProfileCandidate() {
        initComponents();
        setPageImages();
        
        SpeechField.setLineWrap(true);
        SpeechField.setWrapStyleWord(true);
        SpeechField.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        getCandidate();
        
        SaveChangesBtn.setVisible(false);
        CancelChangesBtn.setVisible(false);
        PictureUrlField.setVisible(false);
        
        showEditButtons();
    }

    private void setPageImages(){
        //set logo.
        ImageIcon LogoIcon = new ImageIcon(getClass().getResource("images/the_eagle_logo.png"));
        Image LogoImg = LogoIcon.getImage();
        Image Logo_scaledImg = LogoImg.getScaledInstance(LogoLbl.getWidth()-20, LogoLbl.getHeight()-20, Image.SCALE_SMOOTH);
        LogoLbl.setIcon(new ImageIcon(Logo_scaledImg));
    }
    
    private void getCandidate(){
        try(Connection conn = dbConnect.getConnection()){
            String sql = "SELECT * FROM candidates WHERE canID = ?";
            
            String canID = CanSession.getCanID();
            //canID = "LARRYFIN01";
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setString(1, canID);
            ResultSet rs = pst.executeQuery();
            
            while(rs.next()){
                String Name = rs.getString("canName");
                String Speech = rs.getString("Description");
                String Email = rs.getString("canEmail");
                //String Password = rs.getString("canPassword");
                byte[] picBytes = rs.getBytes("canPhoto");
                
                Font titleFont = new Font("Times New Roman", Font.BOLD, 24);
                Font mainFont = new Font("Papyrus", Font.PLAIN, 18);
        
                Color textColor = new Color(0, 153, 255);
                
                NameField.setText(Name.toUpperCase());
                IDField.setText(canID.toUpperCase());
                if(Speech != null){
                    SpeechField.setText(Speech);
                }
                EmailField.setText(Email);
                
                //Set Picture.
                if(picBytes != null){
                    //ImageIcon icon = new ImageIcon(getClass().getResource("sup-human-aliance.png"));
                    ImageIcon icon = new ImageIcon(picBytes);
                    Image img = icon.getImage();
                    Image scaledImg = img.getScaledInstance(ProfilePicLbl.getWidth(), ProfilePicLbl.getHeight(), Image.SCALE_SMOOTH);
                    ProfilePicLbl.setIcon(new ImageIcon(scaledImg));
                }else{
                    ImageIcon icon = new ImageIcon(getClass().getResource("Lens.jpg"));
                    Image img = icon.getImage();
                    Image scaledImg = img.getScaledInstance(ProfilePicLbl.getWidth(), ProfilePicLbl.getHeight(), Image.SCALE_SMOOTH);
                    ProfilePicLbl.setIcon(new ImageIcon(scaledImg));
                }
                
                NameField.setForeground(textColor);
                IDField.setForeground(textColor);
                SpeechField.setForeground(textColor);
                EmailField.setForeground(textColor);
                
                NameField.setFont(titleFont);
                IDField.setFont(titleFont);
                SpeechField.setFont(mainFont);
                EmailField.setFont(mainFont);

            }
            
        }catch(Exception e){
            
        }
    }
    
    private void showEditButtons(){
        NameField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                SaveChangesBtn.setVisible(true);
                CancelChangesBtn.setVisible(true);
            }
        });
        
        IDField.addKeyListener(new java.awt.event.KeyAdapter(){
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt){
                SaveChangesBtn.setVisible(true);
                CancelChangesBtn.setVisible(true);
            }
        });
        
        SpeechField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                SaveChangesBtn.setVisible(true);
                CancelChangesBtn.setVisible(true);
            }
        });
        
        EmailField.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                SaveChangesBtn.setVisible(true);
                CancelChangesBtn.setVisible(true);
            }
        });
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        LogoLbl = new javax.swing.JLabel();
        label1 = new java.awt.Label();
        ProfilePanel = new javax.swing.JPanel();
        label2 = new java.awt.Label();
        label3 = new java.awt.Label();
        label4 = new java.awt.Label();
        label5 = new java.awt.Label();
        ProfilePicLbl = new javax.swing.JLabel();
        SaveChangesBtn = new javax.swing.JButton();
        CancelChangesBtn = new javax.swing.JButton();
        EmailField = new javax.swing.JTextField();
        IDField = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        SpeechField = new javax.swing.JTextArea();
        NameField = new javax.swing.JTextField();
        ChangePicBtn = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        PictureUrlField = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(0, 0, 102));

        jLabel8.setFont(new java.awt.Font("Times New Roman", 1, 30)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("SHEVAS HOMELAND");

        LogoLbl.setForeground(new java.awt.Color(255, 255, 255));
        LogoLbl.setIcon(new javax.swing.ImageIcon("C:\\Users\\SOP\\Desktop\\New Folder\\blue-eagle-gaming-logo-dark.jpg")); // NOI18N

        label1.setFont(new java.awt.Font("Microsoft JhengHei", 1, 18)); // NOI18N
        label1.setForeground(new java.awt.Color(255, 255, 255));
        label1.setText("Candidate Profile");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(203, 203, 203)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(49, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(LogoLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        ProfilePanel.setBackground(new java.awt.Color(0, 0, 102));

        label2.setFont(new java.awt.Font("Microsoft JhengHei", 1, 18)); // NOI18N
        label2.setForeground(new java.awt.Color(255, 255, 255));
        label2.setText("ID:");

        label3.setFont(new java.awt.Font("Microsoft JhengHei", 1, 18)); // NOI18N
        label3.setForeground(new java.awt.Color(255, 255, 255));
        label3.setText("Name:");

        label4.setFont(new java.awt.Font("Microsoft JhengHei", 1, 18)); // NOI18N
        label4.setForeground(new java.awt.Color(255, 255, 255));
        label4.setText("Email:");

        label5.setFont(new java.awt.Font("Microsoft JhengHei", 1, 18)); // NOI18N
        label5.setForeground(new java.awt.Color(255, 255, 255));
        label5.setText("Speech:");

        ProfilePicLbl.setForeground(new java.awt.Color(255, 255, 255));
        ProfilePicLbl.setIcon(new javax.swing.ImageIcon("C:\\Users\\SOP\\Desktop\\New Folder\\blue-eagle-gaming-logo-dark.jpg")); // NOI18N
        ProfilePicLbl.setText("logo goes");

        SaveChangesBtn.setText("Save Changes");
        SaveChangesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SaveChangesBtnActionPerformed(evt);
            }
        });

        CancelChangesBtn.setText("Cancel Changes");
        CancelChangesBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelChangesBtnActionPerformed(evt);
            }
        });

        EmailField.setBackground(new java.awt.Color(0, 0, 102));
        EmailField.setBorder(null);

        IDField.setBackground(new java.awt.Color(0, 0, 102));
        IDField.setBorder(null);
        IDField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                IDFieldActionPerformed(evt);
            }
        });

        SpeechField.setBackground(new java.awt.Color(0, 0, 102));
        SpeechField.setColumns(20);
        SpeechField.setRows(5);
        SpeechField.setBorder(null);
        jScrollPane1.setViewportView(SpeechField);

        NameField.setBackground(new java.awt.Color(0, 0, 102));
        NameField.setBorder(null);
        NameField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NameFieldActionPerformed(evt);
            }
        });

        ChangePicBtn.setBackground(new java.awt.Color(0, 0, 102));
        ChangePicBtn.setFont(new java.awt.Font("Calibri", 3, 14)); // NOI18N
        ChangePicBtn.setForeground(new java.awt.Color(255, 255, 255));
        ChangePicBtn.setText("Change Picture");
        ChangePicBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ChangePicBtnActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 10)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ckick to Modify");

        javax.swing.GroupLayout ProfilePanelLayout = new javax.swing.GroupLayout(ProfilePanel);
        ProfilePanel.setLayout(ProfilePanelLayout);
        ProfilePanelLayout.setHorizontalGroup(
            ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ProfilePanelLayout.createSequentialGroup()
                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(ProfilePanelLayout.createSequentialGroup()
                                .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel1)
                                        .addGap(279, 279, 279))
                                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                                        .addGap(58, 58, 58)
                                        .addComponent(NameField, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 24, Short.MAX_VALUE))))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, ProfilePanelLayout.createSequentialGroup()
                                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(47, 47, 47)
                                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1)
                                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(IDField, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(EmailField, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addGap(91, 91, 91)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(ProfilePicLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(ProfilePanelLayout.createSequentialGroup()
                                .addComponent(PictureUrlField)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(ChangePicBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(SaveChangesBtn)
                        .addGap(53, 53, 53)
                        .addComponent(CancelChangesBtn)))
                .addGap(55, 55, 55))
        );
        ProfilePanelLayout.setVerticalGroup(
            ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ProfilePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addComponent(ProfilePicLbl, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(ChangePicBtn)
                            .addComponent(PictureUrlField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(ProfilePanelLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(label3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(23, 23, 23)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(IDField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(label5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(22, 22, 22)
                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(EmailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(ProfilePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SaveChangesBtn)
                    .addComponent(CancelChangesBtn))
                .addContainerGap(45, Short.MAX_VALUE))
        );

        jPanel1.setBackground(new java.awt.Color(0, 51, 153));

        BackBtn.setBackground(new java.awt.Color(0, 0, 102));
        BackBtn.setFont(new java.awt.Font("Calibri", 3, 14)); // NOI18N
        BackBtn.setForeground(new java.awt.Color(255, 255, 255));
        BackBtn.setText("Go Back");
        BackBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BackBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(876, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BackBtn)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(ProfilePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(1, 1, 1)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ProfilePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(71, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        HomeCan log = new HomeCan();
        log.setVisible(true);
        this.dispose();
        
    }//GEN-LAST:event_BackBtnActionPerformed

    private void ChangePicBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ChangePicBtnActionPerformed
        SaveChangesBtn.setVisible(true);
        CancelChangesBtn.setVisible(true);
        PictureUrlField.setVisible(true);
        
        JFileChooser fileChooser = new JFileChooser();
        
        FileNameExtensionFilter filter = new FileNameExtensionFilter("jpeg", "jpg", "png", "icon");
        fileChooser.setFileFilter(filter);
        fileChooser.setDialogTitle("Choose an apropriate profile picture");
        
        int result = fileChooser.showOpenDialog(this);
        
        if (result == JFileChooser.APPROVE_OPTION) {
            this.selectedFile = fileChooser.getSelectedFile();
            String filePath = selectedFile.getAbsolutePath();
            
            try{
                this.fis = new FileInputStream(selectedFile);
            }catch(Exception e){
                JOptionPane.showMessageDialog(this, e.getMessage(), "Input Picture ERROR", JOptionPane.WARNING_MESSAGE);
            }
            //Show the PictureUrl.
            PictureUrlField.setText(filePath);


            
        } else {
            JOptionPane.showMessageDialog(this, "No file selected.");
            SaveChangesBtn.setVisible(false);
            CancelChangesBtn.setVisible(false);
        }
    }//GEN-LAST:event_ChangePicBtnActionPerformed

    private void SaveChangesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SaveChangesBtnActionPerformed
        try(Connection conn = dbConnect.getConnection()){
            PreparedStatement pst;
            if(this.fis != null && this.selectedFile != null){
                String sql = "UPDATE candidates SET canID = ?, canName = ?, Description = ?, canPhoto = ?, canEmail = ? WHERE canID = ?";
                pst = conn.prepareStatement(sql);
                pst.setString(1, IDField.getText());
                pst.setString(2, NameField.getText());
                pst.setString(3, SpeechField.getText());
                pst.setBinaryStream(4, this.fis, (int) this.selectedFile.length());
                pst.setString(5, EmailField.getText());
                pst.setString(6, CanSession.getCanID());

                //pst.setString(6, "LARRYFIN01");
            }else{
                String sql = "UPDATE candidates SET canID = ?, canName = ?, Description = ?, canEmail = ? WHERE canID = ?";
                pst = conn.prepareStatement(sql);
                pst.setString(1, IDField.getText());
                pst.setString(2, NameField.getText());
                pst.setString(3, SpeechField.getText());
                pst.setString(4, EmailField.getText());
                pst.setString(5, CanSession.getCanID());

                //pst.setString(5, "LARRYFIN01");
                
                
            }
            
            int rows = pst.executeUpdate();
            if(rows > 0){
                JOptionPane.showMessageDialog(this, "⏩: Updated Successfully");
                CanSession.setCanInfo(IDField.getText(), NameField.getText());
                getCandidate();
                
                SaveChangesBtn.setVisible(false);
                PictureUrlField.setVisible(false);
                CancelChangesBtn.setVisible(false);
                
            }
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_SaveChangesBtnActionPerformed

    private void NameFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NameFieldActionPerformed
        
    }//GEN-LAST:event_NameFieldActionPerformed

    private void IDFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_IDFieldActionPerformed
        
    }//GEN-LAST:event_IDFieldActionPerformed

    private void CancelChangesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelChangesBtnActionPerformed
        getCandidate();
        
        this.fis = null;
        this.selectedFile = null;
        
        SaveChangesBtn.setVisible(false);
        CancelChangesBtn.setVisible(false);
        PictureUrlField.setVisible(false);
    }//GEN-LAST:event_CancelChangesBtnActionPerformed

    
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ProfileCandidate().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton CancelChangesBtn;
    private javax.swing.JButton ChangePicBtn;
    private javax.swing.JTextField EmailField;
    private javax.swing.JTextField IDField;
    private javax.swing.JLabel LogoLbl;
    private javax.swing.JTextField NameField;
    private javax.swing.JTextField PictureUrlField;
    private javax.swing.JPanel ProfilePanel;
    private javax.swing.JLabel ProfilePicLbl;
    private javax.swing.JButton SaveChangesBtn;
    private javax.swing.JTextArea SpeechField;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private java.awt.Label label1;
    private java.awt.Label label2;
    private java.awt.Label label3;
    private java.awt.Label label4;
    private java.awt.Label label5;
    // End of variables declaration//GEN-END:variables
}
