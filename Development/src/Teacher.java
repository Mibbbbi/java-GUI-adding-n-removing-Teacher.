/** This is the Super class
 *  consist of 6 instance variables with respective data types.
 *  last updated: jan26
 */

public class Teacher
{
    private String teacherName;
    private String address;
    private int teacherId;  
    private String employmentStatus; //private access modifier to limit the access.
    private int workingHours;
    private String workingType; //Declaration of private instance variables.
    
    public Teacher(int teacherId,String teacherName,String address,String workingType,String employmentStatus){
        this.teacherId=teacherId;      //parameterized constructor to assign values to instance variables.
        this.teacherName=teacherName;            
        this.address=address;
        this.workingType=workingType;  //this keyword helps to indicate instance variable.
        this.employmentStatus=employmentStatus;
    }
    
    public String getTeacherName(){
        return teacherName;
    }
                                        
    public String getAddress(){
        return address;
    }
    
    public int getTeacherId(){          
        return teacherId;
    }
    
    public String getEmploymentStatus(){    
        return employmentStatus;
    }                   
    
    public int getWorkingHours(){  
        return workingHours;
    }
    
    public String getWorkingType(){
        return workingType;
    }                   /*Accessor/getter methods for each instance variables due to private access modifier
                          return because the method need to return respective values*/
    public void setWorkingHours(int workHours){         //setter or mutator method to take value in the form of parameter.
        workingHours=workHours;
    }
    
    public void display(){
        System.out.println("Teacher ID: "+teacherId);       //printing all the instance variables
        System.out.println("Teacher Name: "+teacherName);               
        System.out.println("Address: "+address);
        System.out.println("Working Type: "+workingType);
        System.out.println("Employment Status: "+employmentStatus);
        if(workingHours<=0){                                        //working hours is always>0. if not given, its default value is 0.
            System.out.println("The value of working hours not detected."); //if working hour is 0 it prints the message.
        }
        else{
         }
    }
}
