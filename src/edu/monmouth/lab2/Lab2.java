package edu.monmouth.lab2;

import java.util.ArrayList;
import java.util.Arrays;

import edu.monmouth.student.Student;

public class Lab2 {

	public static void main(String[] args) {

		final int FIRST_CAPACITY = 10;
		final int SECOND_CAPACITY = 5;
		final int STUDENT_CAPACITY = 5;
		
		int[] first = new int[FIRST_CAPACITY];
		
		Arrays.fill(first, 900);
		
		
		for(int i = 0; i < first.length; i++)
		{
			first[i] = first[i] + i;
		}
		
		
		int[] second = Arrays.copyOf(first, SECOND_CAPACITY);
		
		System.out.println(Arrays.toString(second));
		System.out.println();
		
		
		Student student1 = new Student("John", 20);
		Student student2 = new Student("Mike", 45);
		Student student3 = new Student("Brian", 24);
		Student student4 = new Student("Liam", 19);
		Student student5 = new Student("Lucas", 32);

		Student[] students = new Student[STUDENT_CAPACITY];
		
		students[0] = student1;
		students[1] = student2;
		students[2] = student3;
		students[3] = student4;
		students[4] = student5;
		
		System.out.println(Arrays.toString(students));
		System.out.println();
		
		
		
		ArrayList<Integer> intList = new ArrayList<Integer>();
		
		for(int i = 0; i < first.length; i++)
		{
			intList.add(first[i]);
		}
		
		
		System.out.println(intList.toString());
		System.out.println();
		
		int smallest = intList.get(0);
		
		for(int i = 1; i < intList.size(); i++)
		{
			if(intList.get(i) < smallest)
			{
				smallest = intList.get(i);
			}
		}
		
		System.out.println("Smallest value in intList is: " + smallest);
		System.out.println();
		
		
		
		ArrayList<Student> studentList = new ArrayList<Student>();
		
		studentList.add(student1);
		studentList.add(student2);
		studentList.add(student3);
		studentList.add(student4);
		studentList.add(student5);
		
		System.out.println("Number of student objects in studentList: " + studentList.size());
		System.out.println();
		
		
		int greatestAge = studentList.get(0).getAge();
		
		for(int i = 1; i < studentList.size(); i++)
		{
			if(studentList.get(i).getAge() > greatestAge)
			{
				greatestAge = studentList.get(i).getAge();
			}
		}
		
		System.out.println("The greatest age in studentList is: " + greatestAge);
		
		
	}

}
