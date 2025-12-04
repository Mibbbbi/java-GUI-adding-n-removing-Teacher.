/** This is subclass to Teacher
 * consist of 4 instance variables
 * use of method overriding i.e. display method
 * gradeAssignment method is used for grading the score.
 * last updated: jan26
 */


public class Lecturer extends Teacher
{
    private String department;    //Declaration of variables
    private int yearsOfExperience;
    private int gradedScore;
    private boolean hasGraded;  //instance variables with private access modifier

    public Lecturer(int teacherId,String teacherName,String address,String workingType,String employmentStatus,String department,int yearsOfExperience){
        super(teacherId,teacherName,address,workingType,employmentStatus);   //calling parent/super class constructor with arguments with respective dataTypes. 
        this.gradedScore=0;                                                  
        this.yearsOfExperience=yearsOfExperience;
        this.hasGraded=false;                                        //using constructor to initialize some instance variables
        this.department=department;
    }

    public String getDepartment(){
        return department;
    }

    public int getYearsOfExperience(){                              //accessor methods of each instance variable cause of private access modifier
        return yearsOfExperience;
    }

    public int getGradedScore(){
        return gradedScore;
    }

    public boolean getHasGraded(){
        return hasGraded;
    }

    public void setGradedScore(int gradedScore){                     //a mutator method to set the value of gradedScore(passed as argument).
        this.gradedScore=gradedScore;
    }

    public void gradeAssignment(int gradedScore,String department,int yearsOfExperience){
        if(yearsOfExperience>=5 && department.equals(this.department)){
            if(gradedScore<0 || gradedScore>100){                   //checking validity of the graded score passed in argument
                System.out.println("Please enter the graded score correctly");           
            }
            else if(gradedScore>=70){
                System.out.println("You have secured grade A");
                this.gradedScore=gradedScore;
            }
            else if(gradedScore>=60){
                System.out.println("You have secured grade B");
                this.gradedScore=gradedScore;                       //grading and printing according to the scores
            }
            else if(gradedScore>=50){
                System.out.println("You have secured grade C");
                this.gradedScore=gradedScore;
            }
            else if(gradedScore>=40){
                System.out.println("You have secured grade D");
                this.gradedScore=gradedScore;
            }
            else{
                System.out.println("You have secured grade E");
                this.gradedScore=gradedScore;
            }
            this.hasGraded=true;                                    //hasGraded set to true cause the score is graded.
        }

        else{
            System.out.println("The Assignment hasn't been graded yet.");   //didn't match the required criteria.
        }
    }

    @Override
    public void display(){                  //Overriding the super class method as its own.
        super.display();                    //calling super/parent class method.
        System.out.println("Department :" +department);
        System.out.println("Years of Experience :"+yearsOfExperience);
        if(hasGraded){                                              //checking if the score are graded or not and printing results
            System.out.println("Graded Score :"+gradedScore);
        }else{
            System.out.println("This Assignment hasn't been graded yet.");
        }
    }
}
