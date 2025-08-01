package com.wipro;

//local variable, instance variable, static variable (Varies), final variables (Varies)

// variables are named one and act as a container for storing data, They must be declared with a type

class VariablesStructure
{
	// Non-static or Instance variables --> these are stored in heap
	int id=101;
	String designation="Trainer";
	//stored with object data so it is a part of heap and stored in heap only
	final double price=45.67;
	
	//static variable memory  allocated will be once and also the same will be shared by all objects
	//method area (Meta space) where class definitions,static variables, method info 
	static int count=0; 
	int countVar=10;
	
     // local variable as inside a method or a block
	// Local varaiables memory will be stored in stack. --->temporary stored
	public static void main(String[] args)
	{
		int a =10;
	}
	
	//Inside a Method
	public void Input()
	{
		int age=30;
		String name="Vinni";
		
		//stored in Method Area
		final double cost=56.90;
	}
	
	//Inside a block
	static
	{
		
		// final variables cannot be changed
		//stored in a constant pool
		final int b = 20; // can't be reassigned and stored in a stack(Local context)
		System.out.println("From static block:" + b);
	}
	

}
public class VariablesinJava
{
	static int staticCount=0; // Method Area 
	final double pi=3.14; // Heap (final instance variable)
	String name;//Heap
	
	public void Input1()
	{
		int localVar=300;//stack
		final int localConst=200;//stack
		
		System.out.println(localVar +" " + localConst);
		//you can access without an object reference and if you are calling in same class
		//System.out.println(count);
		System.out.println(staticCount);
	}
	public static void main(String[] ar)
	{
		//object is in heap & reference variables is in stack
		VariablesinJava vij=new VariablesinJava();
		System.out.println(vij.pi);
		vij.Input1();
		System.out.println(vij.staticCount);
		 
		VariablesinJava vij2=new VariablesinJava();
		System.out.println(vij2.staticCount);
	
		VariablesStructure vs= new VariablesStructure();
		System.out.println("Variables Structure Class Object 1" );
		System.out.println(vs.count);
		
    }

}


/*Rule says
 * 1.the class name where your main function is it should be the public and filename should also be the same
 * 2.Class name - should be the pascal case
 * 3.Methods name and variable name -- should be in camel case
 * 4.package name --  all are in small where it contains  your domain name for eg: com.wipro after which we would create subpackages as well.
 * 5.variable name should starts with underscore,Dollar or with characters not a number or any other specialcharacters
 * 6.literals are the meaningful name you provide to a class, variables, methods
 */



