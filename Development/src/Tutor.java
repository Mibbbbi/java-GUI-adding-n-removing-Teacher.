/**This is subclass to Teacher.
 * contains 5 instance variables
 * method overriding as display method
 * performing certain actions through setSalary and removeTutor methods
 * last updated: jan26
 */

public class Tutor extends Teacher
{
    private double salary;
    private String specialization;
    private String academicQualifications;
    private int performanceIndex;
    private boolean isCertified;            //Declaration of instance variables with private access modifiers

    public Tutor(int teacherId,String teacherName,String address,String workingType,String employmentStatus,int workingHours,double salary,String specialization,String academicQualifications,int performanceIndex){
        super(teacherId,teacherName,address,workingType,employmentStatus);          //super constructor is calling in sub constructors when it is made.
        super.setWorkingHours(workingHours);
        this.salary=salary;
        this.specialization=specialization;                                     //initializing some values with parameters
        this.academicQualifications=academicQualifications;
        this.performanceIndex=performanceIndex;
        isCertified=false;
    }

    public double getSalary(){
        return salary;
    }

    public String getSpecialization(){                                  //accessor methods for each instance variables
        return specialization;
    }

    public String getAcademicQualifications(){
        return academicQualifications;
    }

    public int getPerformanceIndex(){
        return performanceIndex;
    }
    
    public boolean isCertified(){
        return isCertified;
    }

    public void setSalary(double salary,int performanceIndex){      //setter or mutator method with few restrictions
        if(performanceIndex>5&&super.getWorkingHours()>20){          //passing salary and performanceIndex as argument to calculate salary for tutors
            if(performanceIndex<=7){
                this.salary=salary+(0.05*salary);                       //assign to instance variable after matching the criteria
            }
            else if(performanceIndex==8 ||performanceIndex==9){
                this.salary=salary+(0.1*salary);
            }
            else if(performanceIndex==10){
                this.salary=salary+(0.2*salary);
            }
            isCertified=true;                                               //then the tutor is certified i.e. setting isCertified true.
        }else{
            System.out.println("Sorry. This salary cannot be approved due to not meting criteria");
        }
    }
    public void removeTutor(){                              //method to remove tutor if they do not meet the criteria
        if(!isCertified){
            this.salary=0.0;    
            this.specialization="0";
            this.academicQualifications="0";
            this.performanceIndex=0;
            isCertified=false;
        }else{
            System.out.println("Tutor is certified.");     //tutor been accepted n salary raised
        }
    }
    
    @Override
    public void display(){                                     /*overriding super method.if certified is true, prints teacher details with new salary
                                                                    certified is false, prints teacher details only*/
        if(!isCertified){                                       
            super.display();
        }else{                                                    
            super.display();
            System.out.println("Salary :" +salary);
            System.out.println("Specialization :"+specialization);
            System.out.println("Academic Qualifications :"+academicQualifications);
            System.out.println("Performance Index :"+performanceIndex);
        }
    }
}
