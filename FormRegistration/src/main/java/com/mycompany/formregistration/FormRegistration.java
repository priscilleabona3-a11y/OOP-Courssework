

package com.mycompany.formregistration;

import javax.swing.*;
import java.awt.*;
import java.time.*;
import java.util.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import com.healthmarketscience.jackcess.Database;
import com.healthmarketscience.jackcess.DatabaseBuilder;
import com.healthmarketscience.jackcess.Table;
import com.healthmarketscience.jackcess.TableBuilder;
import com.healthmarketscience.jackcess.ColumnBuilder;
import com.healthmarketscience.jackcess.DataType;

public class FormRegistration {

    public static void main(String[] args) {
        
        createDatabase();
        
         JLabel title=new JLabel();
        
        title.setText("New Students Registration Form");
        title.setBounds(150,10,600,30);
        title.setFont(new Font(null,Font.BOLD,20));
        
//========================NAME===================================     
       JLabel nameLbel=new JLabel();
       nameLbel.setText("First Name");
       nameLbel.setBounds(10,40,100,30);      
       nameLbel.setFont(new Font(null,Font.BOLD,12));   
       
       JTextField name=new JTextField();
       name.setBounds(110,43,200,25);
       
//==========================LAST NAME=================================     
       JLabel lastNameLbel=new JLabel();
       lastNameLbel.setText("Last Name");
       lastNameLbel.setBounds(10,70,100,30);      
       lastNameLbel.setFont(new Font(null,Font.BOLD,12));   
       
       JTextField LastNameField=new JTextField();
       LastNameField.setBounds(110,73,200,25);
//=========================@MAIL==================================     
       JLabel mail=new JLabel();
       mail.setText("Students Mail");
       mail.setBounds(10,100,100,30);      
       mail.setFont(new Font(null,Font.BOLD,12)); 
      
       
       JTextField mailField=new JTextField();
       mailField.setBounds(110,103,200,25);
       
       
       JLabel mailError=new JLabel();
       mailError.setBounds(330,100,300,30); 
       
       String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
//===========================CONFIRM @MAIL================================     
       JLabel confirmMail=new JLabel();
       confirmMail.setText("Confirm Mail");
       confirmMail.setBounds(10,130,100,30);      
       confirmMail.setFont(new Font(null,Font.BOLD,12));   
       
       JTextField confirmMailField=new JTextField();
       confirmMailField.setBounds(110,133,200,25);
       
       JLabel confirmmailError=new JLabel();
       confirmmailError.setBounds(330,130,100,30);
//==========================PASSWORD=================================     
       JLabel password=new JLabel();
       password.setText("Password");
       password.setBounds(10,160,100,30);      
       password.setFont(new Font(null,Font.BOLD,12));   
       
       JPasswordField passwordField = new JPasswordField();
       passwordField.setBounds(110,163,200,25);
       
        JLabel passwordError = new JLabel();
        passwordError.setBounds(330, 160, 300, 20);
        
        
        // PASSWORD REGEX
        String passwordRegex = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,20}$";
                
        
       
//========================CONFIRM PASSWORD===================================     
       JLabel confirmPassword=new JLabel();
       confirmPassword.setText("Confirm PW");
       confirmPassword.setBounds(10,190,100,30);      
       confirmPassword.setFont(new Font(null,Font.BOLD,12));   
       
       JPasswordField confirmPasswordField=new JPasswordField();
       confirmPasswordField.setBounds(110,193,200,25);
       
       JLabel confirmpasswordError = new JLabel();
        confirmpasswordError.setBounds(330, 190, 300, 20);
        
       
////========================BIRTHDAY=================================== 
         JLabel birthDayLbl=new JLabel();
         birthDayLbl.setText("Date of birth");
         birthDayLbl.setBounds(10,223,100,30);      
         birthDayLbl.setFont(new Font(null,Font.BOLD,12)); 
         
        String[] days = new String[32];
        days[0] = "Day";
        for (int i = 1; i <= 31; i++) {
            days[i] = String.valueOf(i);
        }

        String[] months = {
            "Month","Jan","Feb","Mar","Apr","May","Jun",
            "Jul","Aug","Sep","Oct","Nov","Dec"
        };
         int currentYear = 2026;
            int startYear = 1966;

           
            String[] years = new String[currentYear - startYear + 2];  

            years[0] = "Year"; // first element is "Year"

            for (int i = startYear; i <= currentYear; i++) {
                years[i - startYear + 1] = String.valueOf(i);
            }
        
        JComboBox dayBox = new JComboBox(days);
        dayBox.setBounds(110, 225, 60, 25);
        
        JComboBox monthBox = new JComboBox(months);
        monthBox.setBounds(180, 225, 80, 25);
        
        JComboBox yearBox = new JComboBox(years);
        yearBox.setBounds(280, 225, 80, 25);
        
        
        JLabel ErrorbirthDayLbl=new JLabel();
        ErrorbirthDayLbl.setBounds(290, 225, 300, 25);
     


//========================Gender=================================== 
       JLabel gender=new JLabel("Gender");
       gender.setBounds(10,273,100,30);  
            
       JRadioButton male=new JRadioButton ("Male");
       male.setBounds(110,273,70,30); 
       male.setFocusable(false);
       JRadioButton female=new JRadioButton ("Female");
       female.setBounds(220,273,70,30);
       male.setFocusable(true);
       
       ButtonGroup genderGroup=new ButtonGroup();
       genderGroup.add(male);
       genderGroup.add(female);
       
       JLabel genderError=new JLabel();
       genderError.setBounds(290, 273, 300, 25);
       
       
       
//========================DEPARTMENTS=================================== 

       
       JLabel departmentlbl=new JLabel("Departments");
       departmentlbl.setBounds(10,310,100,30); 
       
        JRadioButton civil=new JRadioButton ("Civil");
        civil.setBounds(40,340,100,30); 
        JRadioButton cscience=new JRadioButton ("Compter Science & engineering");
        cscience.setBounds(40,370,200,30);
        JRadioButton electrical=new JRadioButton ("Electrical");
        electrical.setBounds(40,400,100,30);
        
        JRadioButton eoAndCom=new JRadioButton ("electronic & communication");
        eoAndCom.setBounds(40,430,200,30);
        JRadioButton mechanical=new JRadioButton ("Mechanical");
        mechanical.setBounds(40,460,100,30);
        
        ButtonGroup departmentsGroup=new ButtonGroup();
        departmentsGroup.add(civil);
        departmentsGroup.add(cscience);
        departmentsGroup.add(electrical);
        departmentsGroup.add(eoAndCom);
        departmentsGroup.add(mechanical);
        
        JLabel departmentError=new JLabel();
        departmentError.setBounds(40,490,300,30);
        
        JRadioButton[] departments = {civil, cscience, electrical, eoAndCom, mechanical};
                // Loop through the array to find the selected button
 
        
//========================DISPLAY===================================  
       JLabel display=new JLabel();
       display.setBounds(300,310,300,300); 
       
       JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setLineWrap(true); // wrap lines automatically
        textArea.setWrapStyleWord(true); // wrap by word
        textArea.setBounds(250, 320, 300, 200);
        textArea.setText("YYYY-xxxxx");
        
        
//========================SUBMIT=================================== 

       JButton submit = new JButton("Submit");
submit.setBounds(165,600,120,30);

// ======================== SUBMIT ===================================
submit.addActionListener(e -> {

    String varName = name.getText();
    String varLastName = LastNameField.getText();
    String varmail = mailField.getText();
    String varConfirmMail = confirmMailField.getText();
    String varPassword = new String(passwordField.getPassword());
    String varConfirmPassword = new String(confirmPasswordField.getPassword());
    String day   = (String) dayBox.getSelectedItem();
    String month = (String) monthBox.getSelectedItem();
    String year  = (String) yearBox.getSelectedItem();

    String varbirthDay = "";
    String vardepartment = "";
    String vargender = "";

    boolean allValid = true;

    // ---------- PASSWORD ----------
    if (varPassword.isEmpty() || varName.isEmpty() || varLastName.isEmpty()) {
        passwordError.setText("Password is required or names are missing");
        confirmpasswordError.setText("");
        passwordError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else if (!varPassword.matches(passwordRegex)) {
        passwordError.setText("Min 8 chars, upper, lower, number & symbol");
        passwordError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else {
        passwordError.setText("Password correct");
        passwordError.setForeground(new Color(60, 160, 100));
    }

    if (!varPassword.equals(varConfirmPassword)) {
        confirmpasswordError.setText("Password confirmation does not match");
        confirmpasswordError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else if (varPassword.isEmpty()) {
        confirmpasswordError.setText("");
    } else {
        confirmpasswordError.setText("Password confirmation successful");
        confirmpasswordError.setForeground(new Color(60, 160, 100));
    }

    // ---------- EMAIL ----------
    if (varmail.isEmpty() || varConfirmMail.isEmpty()) {
        mailError.setText("Email fields are required");
        mailError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else if (!varmail.matches(emailRegex)) {
        mailError.setText("Please enter a valid email address");
        mailError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else if (!varmail.equals(varConfirmMail)) {
        confirmmailError.setText("Email addresses do not match");
        confirmmailError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else {
        mailError.setText("Email addresses match");
        mailError.setForeground(new Color(60, 160, 100));
    }

    // ---------- DATE OF BIRTH ----------
    if (day.equals("Day") || month.equals("Month") || year.equals("Year")) {
        ErrorbirthDayLbl.setText("Please select a valid Date of Birth");
        ErrorbirthDayLbl.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else {
        varbirthDay = day + "-" + month + "-" + year;
        ErrorbirthDayLbl.setText("");
    }

    // ---------- GENDER ----------
    if (male.isSelected()) {
        vargender = "M";
    } else if (female.isSelected()) {
        vargender = "F";
    } else {
        genderError.setText("Please select gender");
        genderError.setForeground(new Color(200, 70, 70));
        allValid = false;
    }

    // ---------- DEPARTMENT ----------
    boolean departmentSelected = false;
    for (JRadioButton dept : departments) {
        if (dept.isSelected()) {
            String text = dept.getText();
            switch (text) {
                case "Civil": vardepartment = "C"; break;
                case "Compter Science & engineering": vardepartment = "CSE"; break;
                case "Electrical": vardepartment = "E"; break;
                case "electronic & communication": vardepartment = "EC"; break;
                case "Mechanical": vardepartment = "M"; break;
            }
            departmentSelected = true;
            break;
        }
    }
    if (!departmentSelected) {
        departmentError.setText("Please select a department");
        departmentError.setForeground(new Color(200, 70, 70));
        allValid = false;
    } else {
        departmentError.setText("Department selected successfully");
        departmentError.setForeground(new Color(60, 160, 100));
    }

    // ---------- DISPLAY RESULT & SAVE ----------
    if (allValid) {
        LocalDate today = LocalDate.now();
        


        String studentId = generateStudentIdFromDB();
        

        String record =  studentId + " | " +
                varName + " " + varLastName + " | " +
                vargender + " | " +
                vardepartment + " | " +
                today + " | " +
                varmail;
        textArea.setText(record);

        // Save CSV
        File file = new File("students.csv");
        try (FileWriter fw = new FileWriter(file, true)) {
            if (file.length() > 0) fw.append("\n");
            fw.append(record);
        } catch (IOException ex) {
            ex.printStackTrace();
        }

        // Save to Access DB
        saveStudentToDB(studentId, varName, varLastName, varmail, vargender, vardepartment, varbirthDay);

        // Reset fields
        name.setText(""); LastNameField.setText(""); mailField.setText(""); confirmMailField.setText("");
        passwordField.setText(""); confirmPasswordField.setText("");
        dayBox.setSelectedIndex(0); monthBox.setSelectedIndex(0); yearBox.setSelectedIndex(0);
        genderGroup.clearSelection(); departmentsGroup.clearSelection();
        passwordError.setText(""); confirmpasswordError.setText(""); mailError.setText(""); confirmmailError.setText("");
        ErrorbirthDayLbl.setText(""); genderError.setText(""); departmentError.setText("");
    } else {
        textArea.setText("YYYY-xxxxx");
    }
});


        
//========================CANCEL===================================
        JButton cancel=new JButton("cancel");
        cancel.setBounds(330,600,120,30);
        cancel.addActionListener(e -> {

    // Text fields
    name.setText("");
    LastNameField.setText("");
    mailField.setText("");
    confirmMailField.setText("");
    passwordField.setText("");
    confirmPasswordField.setText("");

    // ComboBoxes (DOB)
    dayBox.setSelectedIndex(0);    // "Day"
    monthBox.setSelectedIndex(0);  // "Month"
    yearBox.setSelectedIndex(0);   // "Year"

    // Radio buttons
    genderGroup.clearSelection();
    departmentsGroup.clearSelection();

    // Error labels
    passwordError.setText("");
    confirmpasswordError.setText("");
    mailError.setText("");
    confirmmailError.setText("");
    ErrorbirthDayLbl.setText("");
    genderError.setText("");
    departmentError.setText("");
    textArea.setText("");

   });
        
       JFrame window=new JFrame();
        
        window.setVisible(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setSize(600,700);
        window.setLayout(null);
        window.getContentPane().setBackground(Color.GRAY);
        
        window.add(title);
        window.add(name);
        window.add(nameLbel);
        window.add(lastNameLbel);
        window.add(LastNameField);
        window.add(mail);
        window.add(mailField);
        window.add(confirmMail);
        window.add(confirmMailField);
        window.add(password);
        window.add(passwordField);
        window.add(confirmPassword);
        window.add(confirmPasswordField);
//      window.add(birthDay);
        window.add(birthDayLbl);
        window.add(male);
        window.add(female);
        window.add(gender);
        window.add(departmentlbl);
        window.add(civil);
        window.add(cscience);
        window.add(electrical);
        window.add(eoAndCom);
        window.add(mechanical);
        window.add(submit);
        window.add(cancel);
        window.add(display);
        window.add(passwordError);
        window.add(confirmpasswordError);
        window.add(mailError);
        window.add(confirmmailError);
        window.add(dayBox);
        window.add(monthBox);
        window.add(yearBox);
        window.add(genderError);
        window.add(departmentError);
        window.add(textArea);

            
  
        
    }
    
    
    public static void createDatabase() {
        try {
        File dbFile = new File("students.accdb");
        if (!dbFile.exists()) {

            // Create a new Access database
            Database db = DatabaseBuilder.create(Database.FileFormat.V2010, dbFile);

            // Define the table and its columns
            TableBuilder tb = new TableBuilder("Students")
                    .addColumn(new ColumnBuilder("ID").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("FirstName").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("LastName").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Email").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Gender").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Department").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("DateOfBirth").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("CreatedDate").setType(DataType.SHORT_DATE_TIME));

            // Create the table in the database
            Table table = tb.toTable(db);

            // Close the database
            db.close();

            System.out.println("Database created: " + dbFile.getAbsolutePath());
        }
    } catch (IOException e) {
        e.printStackTrace();
    }
    }
    
private static void saveStudentToDB(String id, String firstName, String lastName,
                                    String email, String gender, String department,
                                    String birthDate) {
    try {
        File dbFile = new File("students.accdb");
        Database db;

        if (dbFile.exists()) {
            db = DatabaseBuilder.open(dbFile);
        } else {
            db = DatabaseBuilder.create(Database.FileFormat.V2010, dbFile);
        }

        Table studentTable;
        try {
            studentTable = db.getTable("Students");
        } catch (IOException ex) {
            // Table n'existe pas, créer
            studentTable = new TableBuilder("Students")
                    .addColumn(new ColumnBuilder("ID").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("FirstName").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("LastName").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Email").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Gender").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("Department").setType(DataType.TEXT))
                    .addColumn(new ColumnBuilder("BirthDate").setType(DataType.TEXT))
                    
                    
                    .toTable(db);
        }

        // Ajouter la ligne
        studentTable.addRow(id, firstName, lastName, email, gender, department, birthDate,new java.util.Date());
        
        db.close();
        System.out.println("Student saved to .accdb successfully! File location: " + dbFile.getAbsolutePath());

    } catch (IOException ex) {    
    
      System.out.println("Student not saved to .accdb successfully! File location: " );
    }
}

private static String generateStudentIdFromDB() {
    int currentYear = LocalDate.now().getYear();

    try {
        Database db = DatabaseBuilder.open(new File("students.accdb"));
        Table table = db.getTable("Students");

        String lastId = null;

        // Loop through rows to get the last ID
        for (Map<String, Object> row : table) {
            lastId = (String) row.get("ID");
        }

        db.close();

        // If no records yet
        if (lastId == null) {
            return String.format("%d-%04d", currentYear, 1);
        }

        // Split YYYY-xxxx
        String[] parts = lastId.split("-");
        int yearInDb = Integer.parseInt(parts[0]);
        int number = Integer.parseInt(parts[1]);

        // Reset counter if new year
        if (yearInDb != currentYear) {
            return String.format("%d-%04d", currentYear, 1);
        }

        // Increment
        return String.format("%d-%04d", currentYear, number + 1);

    } catch (Exception e) {
        e.printStackTrace();
        return currentYear + "-0001"; // safe fallback
    }
}

    
           
    }     
      
        
    

