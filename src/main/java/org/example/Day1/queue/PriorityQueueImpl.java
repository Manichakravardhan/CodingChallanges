package org.example.Day1.queue;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.PriorityQueue;

public class PriorityQueueImpl {
    public static void main(String[] args) {
        PriorityQueue queue = new PriorityQueue<>();
        Student s1 =  new Student("Mani", 12, "Jaipal Reddy");
        Student s2 = new Student("Cat", 45, "Alexa");
        queue.add(s1);
        queue.add(s2);
        Iterator<Student> iterator = queue.iterator();
        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }

    static class StudentNameComparator implements Comparator<Student> {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.Name.compareTo(o2.Name);
        }
    }

    static class FatherNameComparator implements Comparator<Student> {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.FatherName.compareTo(o2.FatherName);
        }
    }



    static class Student implements Comparable<Student>{
        String Name;
        int id;
        String FatherName;

        public Student(String name, int id, String fatherName) {
            Name = name;
            this.id = id;
            FatherName = fatherName;
        }

        @Override
        public String toString() {
            return "Student{" +
                    "Name='" + Name + '\'' +
                    ", id=" + id +
                    ", FatherName='" + FatherName + '\'' +
                    '}';
        }

        @Override
        public int compareTo(Student o) {
            return this.Name.compareTo(o.Name);
        }
    }




}
