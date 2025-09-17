/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentlist;

/**
 *
 * @author sivagamasrinivasan
 */
public class StudentList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //user interaction
        // define 3 students and print sid, name  
        //Add fourth student
        Student[] list = new Student[4]; // sid, name 
        //array of object declaration
        //create object
        Student s1 = new Student();
        s1.setName("peter");
        s1.setSid(11);
        Student s2 = new Student();
        s2.setName("tarun");
        s2.setSid(12);
         Student s3 = new Student();
        //Adding fourth student to the array
        s3.setName("Naba");
        s3.setSid(13);
        Student s4 = new Student();
        s4.setName("Mary");
        s4.setSid(14);
       // s1,s2,s3 - saved the object in array
       list[0] = s1;
       list[1]=s2;
       list[2]=s3;
       list[3]= s4;
       for(int i=0;i<list.length;i++)
       {
          System.out.println(list[i].getName()+ " "+list[i].getSid());
       }
        
    }
    
}
