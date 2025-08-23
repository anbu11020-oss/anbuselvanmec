package com.example;

public class Student {
   private int rollno;
   private String name;
   private int age;

   public Student(){}
   public student(int rillno, String name, int age){
    this.rollno = rollno;
    this.name = name;
    this.age = age;
   }
   public Student(String name, int age){
    this.name = name;
    this.age = age;
   }
   public int getrollno(){
    return rollno;
   }
   public String getname(){
    return name;
   }
   public int getage(){
    return age;
  }
public void setrollno(int rollno){
    this.rollno = rollno
}
public void setName(String name){
    this.name = name;
}
public void setAge(int age){
    this.age = age;
   }
}
