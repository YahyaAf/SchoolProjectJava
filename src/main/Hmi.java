package main;

import models.Person;
import models.School;
import models.Student;
import models.Teacher;
import services.SchoolServices;
import tools.Actions;

import java.util.Scanner;

public class Hmi {
    private static SchoolServices schoolServices;

    public static void start(){
        Scanner scanner =  new Scanner(System.in);
        School school = Hmi.createSchool();
        System.out.println("Welcome to "+ school.getName()+" in "+school.getAddress());
        String action;

        do{

            System.out.println("Enter your choice :");
            action = scanner.next();

            switch (action){
                case "addStudent":
                    Hmi.addStudent();
                    break;
                case "addTeacher":
                    Hmi.addTeacher();
                    break;
                case "printAllTeachers":
                    Hmi.printAllTeachers();
                    break;
                case "printAllStudents":
                    Hmi.printAllStudents();
                    break;
                case "findStudentByName":
                    Hmi.printDataPersonByName(Actions.STUDENT);
                    break;
                case "findTeacherByName":
                    Hmi.printDataPersonByName(Actions.TEACHER);
                    break;
                case "removeStudent":
                    Hmi.removePerson(Actions.STUDENT);
                    break;
                case "removeTeacher":
                    Hmi.removePerson(Actions.TEACHER);

            }

        }while (!action.equals("exit"));

    }
    private static  School createSchool(){
        School school = new School();
        school.setName("Clarke school programming");
        school.setAddress("Morroco");
        school.setPhoneNumber("05050505022");
        Hmi.schoolServices = new SchoolServices(school);
        return school;
    }

    private static void addStudent(){
        Scanner reader =  new Scanner(System.in);
        Student student = new Student();
        Hmi.setDataPerson(student);
        Hmi.schoolServices.addStudent(student);
    }

    private static void printAllStudents(){
        for(Student student : Hmi.schoolServices.getSchool().getStudents()){
            System.out.println(student.getData());
        }
    }

    private static void addTeacher(){
        Scanner reader =  new Scanner(System.in);
        Teacher teacher = new Teacher();
        Hmi.setDataPerson(teacher);
        Hmi.schoolServices.addTeacher(teacher);
    }

    private static void printAllTeachers(){
        for(Teacher teacher : Hmi.schoolServices.getSchool().getTeachers()){
            System.out.println(teacher.getData());
        }
    }

    private static void setDataPerson(Person p){
        Scanner reader =  new Scanner(System.in);
        System.out.println("Enter the name");
        p.setName(reader.next());
        System.out.println("Enter the age");
        p.setAge(reader.nextInt());
        if(p instanceof Teacher){
            System.out.println("Enter Teacher Salary");
            ((Teacher) p).setSalary(reader.nextFloat());
        }else if(p instanceof Student){
            System.out.println("Enter Student phone number");
            ((Student) p).setParentPhoneNumber(reader.next());
        }
    }

    private static Person findPersonByName(Actions action){
        Scanner reader =  new Scanner(System.in);
        System.out.println("Enter The name");
        String name = reader.next();
        Person p;
        if(action == Actions.STUDENT){
            p = Hmi.schoolServices.getStudentByName(name);
        }else{
            p = Hmi.schoolServices.getTeacherByName(name);
        }
        return p;

    }

    private static void printDataPerson(Person p){
        if(p == null){
            System.out.println("Student not found");
        }else{
            System.out.println(p.getData());
        }
    }

    private static void printDataPersonByName(Actions action){
        Person p = Hmi.findPersonByName(action);
        printDataPerson(p);
    }

    private static void removePerson(Actions action){
        Person p = Hmi.findPersonByName(action);

        if(p instanceof Teacher){
            Hmi.schoolServices.removeTeacher((Teacher) p);
        }else{
            Hmi.schoolServices.removeStudent((Student) p);
        }
    }


}
