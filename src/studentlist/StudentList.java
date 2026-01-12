/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentlist;

/**
 * share this project my remote repository github.con
 * @author sivagamasrinivasan
 */
public class StudentList {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //define and print 3 student information name , sid using array
        Student[] list = new Student[2];//array of objects // peter 1 
        Student s1 = new Student(); // s1 object
        s1.setName("peter");
        s1.setSid(1);
        //store s1  object in array 
        Student s2 = new Student(); // s1 object
        s2.setName("john");
        s2.setSid(2);
//        Student s3 = new Student(); // s1 object
//        s3.setName("khan");
//        s3.setSid(3);
//        list[0]=s1;
//        list[1]=s2;
        //list[2]=s3; //stores objects in array
        for(int i=0;i<list.length;i++)
        {
            System.out.println(list[i].getName() + " "+list[i].getSid());
        }
    }
    
}
