
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TeacherGUI {
    //creating an ArrayList for the object to use for storing data.
    ArrayList<Teacher> teacherInfo=new ArrayList<>();
    // Add a lecturer GUI, is called when main method invoke on button clicked
    public void createLecturerGUI() {
        JFrame lecturerFrame= new JFrame("Adding a Lecturer");
        lecturerFrame.setSize(500,200);
        // dispose on close only closes this frame not the parent frame.
        lecturerFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        JPanel buttonPanel = new JPanel();
        GridBagConstraints gbc = new GridBagConstraints();
        //creating labels
        MyLabel teacherIdLabel = new MyLabel("Teacher ID: ");
        MyLabel teacherNameLabel= new MyLabel("Teacher name: ");
        MyLabel addressLabel = new MyLabel("Address: ");
        MyLabel workingTypeLabel = new MyLabel("Working Type: ");
        MyLabel employmentStatusLabel=new MyLabel("Employment Status: ");
        MyLabel yearsOfExperienceLabel = new MyLabel("Year of Experience: ");
        MyLabel gradedScoreLabel = new MyLabel("Graded score: ");
        MyLabel departmentLabel = new MyLabel("Department: ");

        //creating textFields
        MyTextField teacherIdTF = new MyTextField(11);
        MyTextField teacherNameTF = new MyTextField(11);
        MyTextField addressTF = new MyTextField(11);
        MyTextField workingTypeTF = new MyTextField(11);
        MyTextField employmentStatusTF = new MyTextField(11);
        MyTextField yearsOfExperienceTF = new MyTextField(11);
        MyTextField gradedScoreTF = new MyTextField(11);
        MyTextField departmentTF = new MyTextField(11);

        //add button
        MyButton addButton = new MyButton("ADD");
        addButton.addActionListener(e -> { //adding actionListener to button using Lambda
            //checking for empty text field on GUI
            if(isTextFieldsEmpty(mainPanel)){
                JOptionPane.showMessageDialog(lecturerFrame,"Please enter all fields");
            }else {
                try {//validating teacherID
                    if (checkTeacherID(teacherIdTF.getText())){
                        JOptionPane.showMessageDialog(lecturerFrame,"Please enter TeacherID correctly and above 0.");
                        return;
                    }
                    for (Teacher teacher : teacherInfo) {//searching for existing teacherID
                        if (teacher.getTeacherId() == Integer.parseInt(teacherIdTF.getText())) {
                            JOptionPane.showMessageDialog(lecturerFrame, "The teacher with this ID already exists!",
                                    "Information", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        /*  regex .* 0 or more chars. \d mean digits(0-9) extra \ mean each digit one by one.
                            keeping \\d in between mean any digit appear on 1st, middle or last position. */
                        } else if (teacherNameTF.getText().matches(".*\\d.*")) {
                            JOptionPane.showMessageDialog(lecturerFrame, "Name shouldn't contains any digits! Try" +
                                    "without digits.", "Information", JOptionPane.INFORMATION_MESSAGE);
                            return;
                        }
                    }
                    //adding new object of lecturer to teacher(up casting).
                    Teacher teacher = new Lecturer(Integer.parseInt(teacherIdTF.getText()), teacherNameTF.getText(),
                            addressTF.getText(), workingTypeTF.getText(), employmentStatusTF.getText(),
                            departmentTF.getText(), Integer.parseInt(yearsOfExperienceTF.getText()));
                    teacherInfo.add(teacher);
                    JOptionPane.showMessageDialog(lecturerFrame, "Lecturer Successfully added",
                            "Information", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(lecturerFrame, "Please Enter only number for TeacherID and " +
                            "yearsOfExperience", "Information", JOptionPane.INFORMATION_MESSAGE);
                }
            }
            });
        MyButton clearButton = new MyButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearTextField(mainPanel); //calling method to clear all text field
            }
        });
        //setting up the GUI using grid back constraints.
        gbc.anchor=GridBagConstraints.WEST;
        gbc.ipadx=2;
        gbc.insets=new Insets(2,1,1,1);
        mainPanel.add(teacherIdLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(teacherNameLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(addressLabel,gbc);
        gbc.gridy=3;
        mainPanel.add(workingTypeLabel,gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        mainPanel.add(teacherIdTF,gbc);
        gbc.gridy=1;
        mainPanel.add(teacherNameTF,gbc);
        gbc.gridy=2;
        mainPanel.add(addressTF,gbc);
        gbc.gridy=3;
        mainPanel.add(workingTypeTF,gbc);
        gbc.gridx=2;
        gbc.gridy=0;
        //adding a white space for separation
        mainPanel.add(new JLabel("    "),gbc);
        gbc.gridx=3;
        gbc.gridy=0;
        mainPanel.add(employmentStatusLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(yearsOfExperienceLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(gradedScoreLabel,gbc);
        gbc.gridy=3;
        mainPanel.add(departmentLabel,gbc);
        gbc.gridx=4;
        gbc.gridy=0;
        mainPanel.add(employmentStatusTF,gbc);
        gbc.gridy=1;
        mainPanel.add(yearsOfExperienceTF,gbc);
        gbc.gridy=2;
        mainPanel.add(gradedScoreTF,gbc);
        gbc.gridy=3;
        mainPanel.add(departmentTF,gbc);
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        //adding on center of borderLayout of frame(default)
        lecturerFrame.add(mainPanel);
        //adding on bottom part of borderLayout
        lecturerFrame.add(buttonPanel,BorderLayout.SOUTH);
        lecturerFrame.setVisible(true); //setting the frame visibility to true
    }
    public void createTutorGUI(){
        JFrame tutorFrame= new JFrame("Adding a Tutor");
        tutorFrame.setSize(550,250);
        tutorFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        JPanel buttonPanel = new JPanel();
        GridBagConstraints gbc = new GridBagConstraints();
        MyLabel teacherIdLabel = new MyLabel("Teacher ID: ");
        MyLabel teacherNameLabel= new MyLabel("Teacher name: ");
        MyLabel addressLabel = new MyLabel("Address: ");
        MyLabel workingTypeLabel = new MyLabel("Working Type: ");
        MyLabel employmentStatusLabel=new MyLabel("Employment Status: ");
        MyLabel workingHoursLabel = new MyLabel("Working Hours: ");
        MyLabel salaryLabel = new MyLabel("Salary: ");
        MyLabel specializationLabel= new MyLabel("Specialization: ");
        MyLabel academicQualifyLabel = new MyLabel("Academic Qualification: ");
        MyLabel performanceIndexLabel = new MyLabel("Performance Index: ");

        MyTextField teacherIdTF = new MyTextField(11);
        MyTextField teacherNameTF = new MyTextField(11);
        MyTextField addressTF = new MyTextField(11);
        MyTextField workingTypeTF = new MyTextField(11);
        MyTextField employmentStatusTF = new MyTextField(11);
        MyTextField workingHoursTF = new MyTextField(11);
        MyTextField salaryTF = new MyTextField(11);
        MyTextField specializationTF = new MyTextField(11);
        MyTextField academicQualifyTF = new MyTextField(11);
        MyTextField performanceIndexTF = new MyTextField(11);

        MyButton addButton = new MyButton("ADD");
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(isTextFieldsEmpty(mainPanel)){
                    JOptionPane.showMessageDialog(tutorFrame,"Please enter all fields");
                }else {
                    try {
                        if (checkTeacherID(teacherIdTF.getText())) {
                            JOptionPane.showMessageDialog(tutorFrame, "Invalid ID, must be a number and above 0.");
                            return;
                        }
                        for (Teacher teacher : teacherInfo) {
                            if (teacher.getTeacherId() == Integer.parseInt(teacherIdTF.getText())) {
                                JOptionPane.showMessageDialog(tutorFrame, "The teacher with this ID already " +
                                        "exists! Try with different ID.", "Information", JOptionPane.INFORMATION_MESSAGE);
                                return;
                            } else if (teacherNameTF.getText().matches(".*\\d.*")) {
                                JOptionPane.showMessageDialog(tutorFrame, "Name shouldn't contains any digits! Try" +
                                        "without digits.", "Information", JOptionPane.INFORMATION_MESSAGE);
                                return;
                            }
                        }//up casting and adding tutor object to teacher Arraylist
                        Teacher teacher = new Tutor(Integer.parseInt(teacherIdTF.getText()), teacherNameTF.getText(),
                                addressTF.getText(), workingTypeTF.getText(), employmentStatusTF.getText(),
                                Integer.parseInt(workingHoursTF.getText()), Integer.parseInt(salaryTF.getText()),
                                specializationTF.getText(), academicQualifyTF.getText(),
                                Integer.parseInt(performanceIndexTF.getText()));
                        teacherInfo.add(teacher);
                        JOptionPane.showMessageDialog(tutorFrame, "Tutor Successfully added",
                                "Information", JOptionPane.INFORMATION_MESSAGE);
                    } catch (NumberFormatException ex) { //handling error that occurs when value other than number is passed.
                        JOptionPane.showMessageDialog(tutorFrame, "Please Enter only number for TeacherID, " +
                                "workingHours, Salary and performanceIndex", "Information", JOptionPane.INFORMATION_MESSAGE);
                    }
                }
            }
        });

        MyButton clearButton = new MyButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearTextField(mainPanel);
            }//clearing all text fields.
        });
        //setting up the GUI
        gbc.anchor=GridBagConstraints.WEST;
        gbc.ipadx=2;
        gbc.insets=new Insets(2,1,1,1);
        mainPanel.add(teacherIdLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(teacherNameLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(addressLabel,gbc);
        gbc.gridy=3;
        mainPanel.add(workingTypeLabel,gbc);
        gbc.gridy=4;
        mainPanel.add(employmentStatusLabel,gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        mainPanel.add(teacherIdTF,gbc);
        gbc.gridy=1;
        mainPanel.add(teacherNameTF,gbc);
        gbc.gridy=2;
        mainPanel.add(addressTF,gbc);
        gbc.gridy=3;
        mainPanel.add(workingTypeTF,gbc);
        gbc.gridy=4;
        mainPanel.add(employmentStatusTF,gbc);
        gbc.gridy=0;
        gbc.gridx=2;
        mainPanel.add(new JLabel("  "));
        gbc.gridx=3;
        mainPanel.add(workingHoursLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(salaryLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(specializationLabel,gbc);
        gbc.gridy=3;
        mainPanel.add(academicQualifyLabel,gbc);
        gbc.gridy=4;
        mainPanel.add(performanceIndexLabel,gbc);
        gbc.gridx=4;
        gbc.gridy=0;
        mainPanel.add(workingHoursTF,gbc);
        gbc.gridy=1;
        mainPanel.add(salaryTF,gbc);
        gbc.gridy=2;
        mainPanel.add(specializationTF,gbc);
        gbc.gridy=3;
        mainPanel.add(academicQualifyTF,gbc);
        gbc.gridy=4;
        mainPanel.add(performanceIndexTF,gbc);
        buttonPanel.add(addButton);
        buttonPanel.add(clearButton);
        tutorFrame.add(mainPanel);
        tutorFrame.add(buttonPanel,BorderLayout.SOUTH);
        tutorFrame.setVisible(true);
    }
    public void gradeAssignmentGUI(){
        JFrame gradeFrame = new JFrame("Grading Assignments");
        gradeFrame.setSize(350,200);
        gradeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        JPanel buttonPanel = new JPanel();
        GridBagConstraints gbc= new GridBagConstraints();

        MyLabel teacherIdLabel = new MyLabel("Teacher ID: ");
        MyLabel gradedScoreLabel = new MyLabel("Graded score: ");
        MyLabel departmentLabel = new MyLabel("Department: ");
        MyLabel yearsOfExperienceLabel = new MyLabel("Year of Experience: ");

        MyTextField teacherIdTF = new MyTextField(11);
        MyTextField gradedScoreTF = new MyTextField(11);
        MyTextField departmentTF = new MyTextField(11);
        MyTextField yearsOfExperienceTF = new MyTextField(11);

        MyButton gradeButton = new MyButton("Grade");
        gradeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean lecturerMatch= false;
                if(isTextFieldsEmpty(mainPanel)){
                    JOptionPane.showMessageDialog(gradeFrame,"Please enter all fields");
                }else {
                    if (checkTeacherID(teacherIdTF.getText())){
                        JOptionPane.showMessageDialog(gradeFrame,"Invalid ID, must be a number and above 0");
                    }
                    for (Teacher teacher : teacherInfo) {
                        if (teacher.getTeacherId() == Integer.parseInt(teacherIdTF.getText())) {
                            if (teacher instanceof Lecturer) {
                                Lecturer lecturer= (Lecturer) teacher; //down casting teacher to lecturer after verifying it is instance of lecturer.
                                try {
                                    int gradedScore = Integer.parseInt(gradedScoreTF.getText());
                                    int yearsOfExp = Integer.parseInt(yearsOfExperienceTF.getText());
                                    lecturer.gradeAssignment(gradedScore,departmentTF.getText(),yearsOfExp);
                                    if(lecturer.getDepartment().equals(departmentTF.getText()) && yearsOfExp>=5){
                                        if(gradedScore<0 || gradedScore>100){                   //checking validity of the graded score passed in argument
                                            JOptionPane.showMessageDialog(gradeFrame,"Please enter the graded score correctly",
                                            "Warning",JOptionPane.WARNING_MESSAGE);
                                        }else if(gradedScore>=70){
                                            JOptionPane.showMessageDialog(gradeFrame,"Secured grade A",
                                            "Information",JOptionPane.INFORMATION_MESSAGE);
                                        }else if(gradedScore>=60){
                                            JOptionPane.showMessageDialog(gradeFrame,"Secured grade B",
                                            "Information",JOptionPane.INFORMATION_MESSAGE);
                                        }else if(gradedScore>=50){
                                            JOptionPane.showMessageDialog(gradeFrame,"Secured grade C",
                                            "Information",JOptionPane.INFORMATION_MESSAGE);
                                        }else if(gradedScore>=40){
                                            JOptionPane.showMessageDialog(gradeFrame,"Secured grade D",
                                            "Information",JOptionPane.INFORMATION_MESSAGE);
                                        }else{
                                            JOptionPane.showMessageDialog(gradeFrame,"Secured grade E",
                                            "Information",JOptionPane.INFORMATION_MESSAGE);
                                        }
                                    }else{
                                            JOptionPane.showMessageDialog(gradeFrame,"Lecturer didn't meet the requirement!");
                                            return;
                                    }

                                }catch (NumberFormatException ex){
                                    JOptionPane.showMessageDialog(gradeFrame,"Score should be in numbers!");
                                }
                                lecturerMatch=true;
                            }
                            else{
                                JOptionPane.showMessageDialog(gradeFrame,"ID does not belong to Lecturer!",
                                        "Information",JOptionPane.INFORMATION_MESSAGE);
                            }
                        }
                    }
                    if(!lecturerMatch){
                        JOptionPane.showMessageDialog(gradeFrame,"Sorry, couldn't find a lecturer with this ID.");
                    }
                }
            }
        });

        MyButton clearButton = new MyButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearTextField(mainPanel);
            }
        });

        gbc.anchor=GridBagConstraints.WEST;
        gbc.ipadx=2;
        gbc.insets=new Insets(2,1,1,1);
        mainPanel.add(teacherIdLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(yearsOfExperienceLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(departmentLabel,gbc);
        gbc.gridy=3;
        mainPanel.add(gradedScoreLabel,gbc);
        gbc.gridy=0;
        gbc.gridx=1;
        mainPanel.add(teacherIdTF,gbc);
        gbc.gridy=1;
        mainPanel.add(yearsOfExperienceTF,gbc);
        gbc.gridy=2;
        mainPanel.add(departmentTF,gbc);
        gbc.gridy=3;
        mainPanel.add(gradedScoreTF,gbc);
        buttonPanel.add(gradeButton);
        buttonPanel.add(clearButton);
        gradeFrame.add(mainPanel);
        gradeFrame.add(buttonPanel,BorderLayout.SOUTH);
        gradeFrame.setVisible(true);

    }
    public void setSalaryGUI(){
        JFrame salaryFrame = new JFrame("Tutor's Salary calculation");
        salaryFrame.setSize(350,250);
        salaryFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel mainPanel = new JPanel(new GridBagLayout());
        JPanel buttonPanel = new JPanel();
        GridBagConstraints gbc= new GridBagConstraints();

        MyLabel teacherIdLabel = new MyLabel("Teacher ID: ");
        MyLabel salaryLabel = new MyLabel("Salary: ");
        MyLabel performanceIndexLabel = new MyLabel("Performance Index: ");

        MyTextField teacherIdTF = new MyTextField(11);
        MyTextField salaryTF = new MyTextField(11);
        MyTextField performanceIndexTF = new MyTextField(11);

        MyButton setButton = new MyButton("SET");
        setButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean tutorMatch=false;
                if (isTextFieldsEmpty(mainPanel)) {
                    JOptionPane.showMessageDialog(salaryFrame, "Please enter all fields");
                } else {
                    if (checkTeacherID(teacherIdTF.getText())){
                        JOptionPane.showMessageDialog(salaryFrame,"Id should be number above 0");
                    }
                    for (Teacher teacher : teacherInfo) {
                        try {
                            if (teacher.getTeacherId() == Integer.parseInt(teacherIdTF.getText())) {
                                if (teacher instanceof Tutor) {
                                    Tutor tutor = (Tutor) teacher;//down casting
                                    tutor.setSalary(Integer.parseInt(salaryTF.getText()),//calling method from main class
                                            Integer.parseInt(performanceIndexTF.getText()));
                                    if (tutor.isCertified()) { // if isCertified is true
                                        JOptionPane.showMessageDialog(salaryFrame, "Tutor salary was updated successfully."
                                                , "Information", JOptionPane.INFORMATION_MESSAGE);
                                    } else {
                                        JOptionPane.showMessageDialog((salaryTF), "Tutor did not met the criteria for salary" +
                                                "updating!!", "Information", JOptionPane.INFORMATION_MESSAGE);
                                    }
                                    tutorMatch=true;
                                }
                            }
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(salaryFrame, "Please enter numbers only for each fields!");
                            return;
                        }
                    }
                    if(!tutorMatch){
                        JOptionPane.showMessageDialog(salaryFrame,"Sorry, couldn't find a tutor with this ID.");
                    }
                }
            }

        });

        MyButton clearButton = new MyButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearTextField(mainPanel);
            }
        });

        gbc.anchor=GridBagConstraints.WEST;
        gbc.ipadx=2;
        gbc.insets=new Insets(2,1,1,1);
        mainPanel.add(teacherIdLabel,gbc);
        gbc.gridy=1;
        mainPanel.add(salaryLabel,gbc);
        gbc.gridy=2;
        mainPanel.add(performanceIndexLabel,gbc);
        gbc.gridx=1;
        gbc.gridy=0;
        mainPanel.add(teacherIdTF,gbc);
        gbc.gridy=1;
        mainPanel.add(salaryTF,gbc);
        gbc.gridy=2;
        mainPanel.add(performanceIndexTF,gbc);

        buttonPanel.add(setButton);
        buttonPanel.add(clearButton);
        salaryFrame.add(mainPanel);
        salaryFrame.add(buttonPanel,BorderLayout.SOUTH);
        salaryFrame.setVisible(true);
    }
    public void removeTutorGUI(){
        JFrame removeFrame = new JFrame("Remove a Tutor");
        removeFrame.setLayout(new GridLayout(3,1));
        removeFrame.setSize(400,200);
        removeFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel buttonPanel = new JPanel();
        JPanel mainPanel = new JPanel();

        MyLabel teacherIdLabel = new MyLabel("Teacher ID: ");
        MyTextField teacherIdTF = new MyTextField(11);
        MyButton removeButton = new MyButton("Remove");
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (isTextFieldsEmpty(mainPanel)) {
                    JOptionPane.showMessageDialog(removeFrame,"Please enter the text field!");
                }else{
                    if (checkTeacherID(teacherIdTF.getText())){
                        JOptionPane.showMessageDialog(removeFrame,"Invalid ID, must be a number and above 0");
                        return;
                    }
                    for (Teacher teacher : teacherInfo) {
                        if (teacher instanceof Tutor) {
                                if (teacher.getTeacherId() == Integer.parseInt(teacherIdTF.getText())) {
                                    Tutor tutor=(Tutor) teacher;
                                    if (!tutor.isCertified()){
                                        tutor.removeTutor();//calling the method from the main class
                                        teacherInfo.remove(teacher);//removing teacher from arraylist if not certified.
                                        JOptionPane.showMessageDialog(removeFrame, teacher.getTeacherName() +
                                                " was successfully removed from tutors!!");
                                        return; // exits the methods
                                    }else{
                                        JOptionPane.showMessageDialog(removeFrame, teacher.getTeacherName() +
                                                " is certified and cannot be removed.!!");
                                        return;
                                    }

                                }
                        }
                    }//tutor is not found and process goes till here
                    JOptionPane.showMessageDialog(removeFrame,"Sorry! couldn't " +
                                            "find the Tutor with this ID.");
                }
            }
        });

        MyButton clearButton = new MyButton("Clear");
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                teacherIdTF.setText("");
            }
        });
        buttonPanel.add(removeButton);
        buttonPanel.add(clearButton);
        mainPanel.add(teacherIdLabel);
        mainPanel.add(teacherIdTF);
        removeFrame.add(new JLabel(" "));
        removeFrame.add(mainPanel);
        removeFrame.add(buttonPanel);
        removeFrame.setVisible(true);

    }
    public void displayGui(){
        JFrame displayFrame = new JFrame("Display");
        displayFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc= new GridBagConstraints();
        displayFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        MyLabel lecturerLabel = new MyLabel("Lecturers");
        MyLabel tutorLabel = new MyLabel("Tutors");
        int lecturerRow=0;
        int tutorRow=0;
        for(Teacher teacher : teacherInfo){// calculating the number of lecturers in arraylist for creating empty array
            if(teacher instanceof Lecturer){
                lecturerRow++;
            }
            else if (teacher instanceof Tutor){// calculating number of tutors
                tutorRow++;
            }
        }
        //setting headings
        String[] lecturerHeading={"ID","Name","Address","Work Type","Status","Department","Experience(year)","Score","Graded"};
        String[] tutorHeading={"ID","Name","Address","Work Type","Status","Salary","Specialization",
                "Qualification","Performance","Certified","Work Hours"};
        //array storing preferred size to column.
        int[] lecturerColumnWidth={5,100,100,70,100,100,70,70,70};
        int[] tutorColumnWidth={5,100,100,70,70,70,100,100,100,50,50};
        //invoking method that creates 2d array for both lecturer and tutor
        Object[][] lecturer2dArray=arrayCreation(lecturerRow, lecturerHeading.length,Lecturer.class);
        Object[][] tutor2dArray = arrayCreation(tutorRow,tutorHeading.length,Tutor.class);
        //adding data and heading to tables
        MyTable lecturerTable = new MyTable(lecturer2dArray,lecturerHeading);
        MyTable tutorTable = new MyTable(tutor2dArray,tutorHeading);
        //creating a JScrollPane for tables
        JScrollPane lecturerSPane= new JScrollPane(lecturerTable);
        JScrollPane tutorSPane= new JScrollPane(tutorTable);
        lecturerSPane.setBorder(new LineBorder(new Color(0,0,0),3));
        tutorSPane.setBorder(new LineBorder(new Color(0,0,0),3));
        //setting preferred size to column
        for (int i = 0; i < tutorColumnWidth.length; i++) {
            if(i < lecturerColumnWidth.length){
                lecturerTable.getColumnModel().getColumn(i).setPreferredWidth(lecturerColumnWidth[i]);
            }
            tutorTable.getColumnModel().getColumn(i).setPreferredWidth(tutorColumnWidth[i]);
        }
        //insets for margin for each grid bag constraints usage
        gbc.insets=new Insets(5,5,5,5);
        displayFrame.add(lecturerLabel,gbc);
        gbc.gridy=1;
        displayFrame.add(lecturerSPane,gbc);
        gbc.gridy=2;
        displayFrame.add(new JLabel(" "),gbc);
        gbc.gridy=3;
        displayFrame.add(tutorLabel,gbc);
        gbc.gridy=4;
        displayFrame.add(tutorSPane,gbc);
        displayFrame.pack(); // pack method wraps the frame to required size that the component in it takes.
        displayFrame.setVisible(true);
        
    }
    //Class<?> refers to class parameter and <?> is a wildcard that accepts any type(String,int,etc) of class.
    public Object[][] arrayCreation(int row, int col,Class<?> clazz){
        Object[][] array2d= new Object[row][col];  //initializing a 2dimension Object array
        int a=0;
        if(clazz==Lecturer.class) {
            for (Teacher teacher : teacherInfo) {
                if (clazz.isInstance(teacher)) {     //checking if the object belongs to the parameter class
                    Lecturer lecturer =(Lecturer) teacher;
                    Object[] lecturerArray={lecturer.getTeacherId(),lecturer.getTeacherName(),lecturer.getAddress(),lecturer.getWorkingType()
                        ,lecturer.getEmploymentStatus(),lecturer.getDepartment(),lecturer.getYearsOfExperience(),lecturer.getGradedScore(),lecturer.getHasGraded()};
                    array2d[a] = lecturerArray;                 //creating a single dimension array n adding it to the 2d array row
                    a++;                            //increasing the indexing to add on next index
                }
            }
        }else{
            for (Teacher teacher : teacherInfo) {
                if (clazz.isInstance(teacher)) {     //checking if the object belongs to the parameter class
                    Tutor tutor=(Tutor) teacher;
                    Object[] tutorArray={tutor.getTeacherId(),tutor.getTeacherName(),tutor.getAddress(),tutor.getWorkingType(),
                            tutor.getEmploymentStatus(),tutor.getSalary(),tutor.getSpecialization(),
                            tutor.getAcademicQualifications(),tutor.getPerformanceIndex(),tutor.isCertified(),tutor.getWorkingHours()};
                    array2d[a] = tutorArray;                 //creating a single dimension array n adding it to the 2d array row
                    a++;                         //increasing the indexing to add on next index
                }
            }
        }
        return array2d;
    }
    public boolean isTextFieldsEmpty(JPanel panel){
        //parameter JPanel to read all the components of it.
        for (Component component : panel.getComponents()) {
            if (component instanceof JTextField) {
                JTextField textField = (JTextField) component;
                //checking whether the text fields are blank
                if (textField.getText().isBlank()){
                    return true;
                }
            }
        }
        return false;
    }
    public void clearTextField(JPanel panel) {
        //parameter JPanel to read all the components of it.
        for (Component component : panel.getComponents()) {
            //if the component is instance of JTextField then action is performed
            if (component instanceof JTextField) {
                //downing casting the component to JTextField.
                JTextField textField = (JTextField) component;
                textField.setText(""); // Clearing text field
            }
        }
    }
    public boolean checkTeacherID(String teacherID){
        //try catch for value other than number and number limited to above 0.
        try {
            if (Integer.parseInt(teacherID) < 1) {
                return true;
            }
        }catch (NumberFormatException ex){
            return true;
        }
        return false;
    }
    //main Entry point of the code
    public static void main(String[] args) {
        TeacherGUI guiMain= new TeacherGUI(); //object of the class
        JFrame menuFrame= new JFrame("Menu");

        menuFrame.setSize(400,400);
        menuFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel twoPanel = new JPanel(new GridLayout(1,2));
        JPanel lecturerPanel= new JPanel(new GridBagLayout());
        JPanel tutorPanel = new JPanel(new GridBagLayout());
        JPanel displayPanel = new JPanel();

        GridBagConstraints gbc = new GridBagConstraints();

        JLabel titleLabel = new JLabel("Welcome to ICP.");
        titleLabel.setBackground(new Color(108, 201, 178));
        titleLabel.setOpaque(true);
        titleLabel.setBorder(new EmptyBorder(10,0,10,0));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setFont(new Font("serif",Font.BOLD,21));


        MyButton lecturerButton = new MyButton("Add a Lecturer");
        lecturerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.createLecturerGUI();
            }//calling the method
        });
        MyButton tutorButton = new MyButton("Add a tutor");
        tutorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.createTutorGUI();
            }//method that create new frame
        });
        MyButton gradeAssignmentButton = new MyButton("Grade Assignment");
        gradeAssignmentButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.gradeAssignmentGUI();
            }
        });
        MyButton setSalaryButton =new MyButton("Set Salary");
        setSalaryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.setSalaryGUI();
            }
        });
        MyButton removeTutorButton = new MyButton("Remove Tutor");
        removeTutorButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.removeTutorGUI();
            }
        });
        MyButton displayButton = new MyButton("Display");
        displayButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guiMain.displayGui();
            }
        });

        gbc.insets=new Insets(10,5,0,5);
        lecturerPanel.add(lecturerButton,gbc);
        tutorPanel.add(tutorButton,gbc);
        gbc.gridy=1;
        lecturerPanel.add(gradeAssignmentButton,gbc);
        tutorPanel.add(setSalaryButton,gbc);
        gbc.gridy=2;
        tutorPanel.add(removeTutorButton,gbc);
        menuFrame.add(titleLabel,BorderLayout.NORTH);
        twoPanel.add(lecturerPanel);
        twoPanel.add(tutorPanel);
        menuFrame.add(twoPanel);
        displayPanel.add(displayButton);
        menuFrame.add(displayPanel,BorderLayout.SOUTH);
        menuFrame.setVisible(true);
    }
}