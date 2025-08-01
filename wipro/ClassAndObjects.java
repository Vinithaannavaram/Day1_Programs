package com.wipro;
import java.util.Scanner;
//class is a blueprint or a template that contains member(attributes) or member functions
class Employee
{
	// stored in heap
	int empId;
	String name;
	int age;
	String designation;
	
	//this is a special type of method where classname and constructor name are same
	//memory of class instances or non static variables
	//stored in method area
	//void does not return anything
	// No args constructor
	/*Employee()
	{
		
	}*/
	//Args Based constructor
	Employee(int empId, String name, int age, String designation)
	{
		//this.empId is used to refer the class or instance variable
		// this resolves the ambiguity between the instance variable and local variables if names are same
		// this also represents as an object of current class
		this.empId=empId;
		this.name=name;
		this.age=age;
		this.designation=designation;
		System.out.println(empId + " " + name +" " + age + " " + designation );
		
	}
	
	//this is a member function or a method of a class -- functionality
	public int Input(int a,int b)
	{
		int result=a+b;
		return result;
		//System.out.println("The result is :" +result);
	   //System.out.println("Input method Called");
	}
	
	//this is a member function or a method of a class -- functionality
	public void Display(String organization)
	{
		System.out.println("You are from :" + organization);	
	}
}
public class ClassAndObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Scanner is used to take Input from the console using the keyboard and
		//System.in defines or tell to scanner where to read from
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your id : ");
		int id=sc.nextInt();
		
		System.out.println("Enter your name : ");
		String name=sc.next();
		
		System.out.println("Enter your age : ");
		int age=sc.nextInt();
		
		System.out.println("Enter your designation : ");
		String designation=sc.next();
		
		//Creating an object of a class where object is an entity which has its own identity
		// object has its own state and behaviour
		Employee employee = new Employee(id, name,age, designation);
		employee.Input(23,45);
		employee.Display("Wipro");
	}

}

/*
 * Constructor rules are given below:
 * 1.class name as same as constructor name
 * 2.No return type
 * 3.It can be default,public,parameterized or overloaded
 */
