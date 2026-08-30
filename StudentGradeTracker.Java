import java.util.Scanner;
import java.util.Arrays;

public class StudentGradeTracker{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter The Number Of The Students:");
        int students=sc.nextInt();
        System.out.print("Enter The Number Of The Subjects:");
        int subjects=sc.nextInt();
        int[][] marks=new int[students][subjects];
        System.out.println("Enter Marks:");
        for(int i=0;i<students;i++){
            System.out.println("Student "+(i+1)+":");
            for(int j=0;j<subjects;j++){
            System.out.print("Subject "+(j+1)+":");
            marks[i][j]=sc.nextInt();
            }
        }

        int choice;
        do{
            System.out.println("===============================================");
            System.out.println("                 RESULTS                       ");
            System.out.println("===============================================");
            System.out.println("1.Display Marks");
            System.out.println("2.Student Total & Average");
            System.out.println("3.Subject-wise Average");
            System.out.println("4.Grade");
            System.out.println("5.Highest Scorer");
            System.out.println("6.Lowest Scorer");
            System.out.println("7.Pass / Fail Count");
            System.out.println("8.Exit");

            System.out.println("===============================================");
            System.out.print("Enter Your Choice:");
            choice=sc.nextInt();

            switch(choice){
                case 1:
                    System.out.println("=== Display Marks ===");
                    for(int i=0;i<students;i++){
                        System.out.println("Student "+(i+1)+" :");
                        for(int j=0;j<subjects;j++){
                        System.out.println("Subject "+(j+1)+" : "+marks[i][j]);
                        }
                    }
                    break;
                case 2:
                    System.out.println(" === Student Total & Average ===");
                    for(int i=0;i<students;i++){
                        int total=0;
                    
                        for(int j=0;j<subjects;j++){
                            total+=marks[i][j];
                            
                        }
                        double average=(double) total/subjects;

                        System.out.println("Student "+(i+1)+" : ");
                        System.out.println("Total Marks: "+total);
                        System.out.println("Average Marks: "+average);
                    }
                    break;
                case 3:
                    System.out.println("=== Subject-wise Average ===");
                    for(int j=0;j<subjects;j++){
                        int total=0;
                        for(int i=0;i<students;i++){
                        
                            total+=marks[i][j]; 

                        }

                        double average=(double)total/students;
                        System.out.println("Subject "+(j+1)+" Average : "+average);
                    }
                    break;
                case 4:
                    System.out.println("=== Grade ===");
                    
                     for(int i=0;i<students;i++){
                        int total=0;
                    
                        for(int j=0;j<subjects;j++){
                            total+=marks[i][j];
                            
                        }
                        double average=(double) total/subjects;
                        System.out.println("Student "+(i+1)+" : ");

                         if(average>=90 && average<100){
                            System.out.println("GRADE:A");
                         }else if(average>=80 && average<90){
                            System.out.println("GRADE:B");
                         }else if(average >=70 && average<80){
                            System.out.println("GRADE:C");
                         }else if(average >=60 && average<70){
                            System.out.println("GRADE:D");
                         }else{
                            System.out.println("GRADE:E");
                         }
                        
                        
                    }
                     break;

                case 5:
                    System.out.println("=== Highest Scorer ===");
                    int highest=0;
                    int highestStudent=0;
                    for(int i=0;i<students;i++){
                        int total=0;
                        for(int j=0;j<subjects;j++){
                            total+=marks[i][j];
                            
                        }

                        if(total>highest){
                            highest=total;
                            highestStudent=i;
                        }

                    }
                    
                        System.out.println("Highest Marks : "+highest);
                        System.out.println("Highest Scorer Student "+(highestStudent+1));

                    break;
                case 6:
                    int lowest=Integer.MAX_VALUE;
                    int lowestStudent=0;
                         for(int i=0;i<students;i++){
                        int total=0;
                        for(int j=0;j<subjects;j++){
                            total+=marks[i][j];
                            
                        }

                        if(total<lowest){
                            lowest=total;
                            lowestStudent=i;
                        }

                }
                
                        System.out.println("Lowest Marks : "+lowest);
                        System.out.println("Lowest Scorer Student "+(lowestStudent+1));

                break;

                case 7:
                    int pass=0;
                    int fail=0;
                    
                    for(int i=0;i<students;i++){
                        boolean isPass=true;
                        for(int j=0;j<subjects;j++){
                if(marks[i][j]<35){
                    isPass=false;
                    break;
                }}
                            if(isPass){
                                pass++;
                            }else{
                                fail++;
                            }
                        }
                    
                    System.out.println("Pass Students: "+pass);
                    System.out.println("Fail Students: "+fail);
                    break;
                
                case 8:
                    System.out.println("Thank you for using Student Marks Analyzer");
                    break;
                
                default:
                    System.out.println("Invalid Choice!!!");
            }
        }while(choice!=8);
     sc.close();
    }
}