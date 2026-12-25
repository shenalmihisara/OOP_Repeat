

/*class Car{
	String brand;
	String colour;
	
	void driver(){
		System.out.println("car is driving");
	}
}
class Demo{
	public static void main(String[]  args){
		Car c1 = new Car();
		Car c2 = new Car();
		
		c1.brand = "toyota";
		c1.colour = "red";
		
		System.out.println(c1.brand);
		System.out.println(c1.colour);
		
		c1.driver();

		c1.brand = "BMW";
		c1.colour = "Black";
		
		System.out.println(c1.brand);
		System.out.println(c1.colour);
		
		c1.driver();
	}	
}*/

//===============Attribute & Methode=================
/*class Car{
	String brand;
	String colour;
	
	void drive(){
		System.out.println("car is driving");
	}
	
	void brake(){
		System.out.println("car is breaking");
	}
}

class Demo{
	public static void main(String[] args){
		Car c1 = new Car();
		
		System.out.println(c1);
		
		c1.brand = "Toyota";
		c1.colour = "Black";
		
		System.out.println(c1.brand);
		System.out.println(c1.colour);
		
		c1.drive();
		c1.brake();
	}
}*/

//==========================activity===================

/*class Student{
	int id;
	String name;
	int age;
	
	void printDetails(){
		System.out.println("id : " + id);
		System.out.println("name : " + name);
		System.out.println("age : " + age);
	}
}

class Demo{
	public static void main(String[] args){
		Student student1 = new Student();
		Student student2 = new Student();
		
		student1.id = 1001;
		student1.name = "Shenal";
		student1.age = 19;
		
		student2.id = 1002;
		student2.name = "Sithum";
		student2.age = 22;
		
		student1.printDetails();
		System.out.println("");
		student2.printDetails();
	}
}*/

//=================static===================

/*class Student{
		String name; 
		
		static void print(Student student){
			student.name = "shenal";
			System.out.println(student.name);
		}
	}

class Demo{
	public static void main(String[] args){
		Student student1 = new Student();
		Student student2 = new Student();
		
		student1.print(student1);
		student1.print(student2);
		
		System.out.println(student1.name = "shenal");
		System.out.println(student2.name = "sithum");
		//System.out.println(Student.name = "nisal");
	}
}*/

//====================constructor=========================

/*class Student{
	int id;
	String name;
	int age;
	
	Student(){
		id = 1001;
		name = "Shenal";
		age = 19;
	}
	
	void print(){
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}
class Demo{
	public static void main(String[] args){
		Student s1 = new Student();
		Student s2 = new Student();
		
		s1.id = 1002;
		s1.name = "sithum";
		s1.age = 22;
		
		s1.print();
		s2.print();
	}
}*/

//=================parametarized constructor===================

/*class Student{
	int id;
	String name;
	int age;
	
	Student(int id, String name, int age){
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	void print(){
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}
class Demo{
	public static void main(String[] args){
		Student s1 = new Student(1001,"Shenal",19);
		Student s2 = new Student(1002,"Sithum",22);
		
		s1.print();
		s2.print();
	}
}*/

//================constrocture overloading=====================

/*class Student{
	int id;
	String name;
	int age;
	
	Student(){
		System.out.println("Empty Constrocture....");
	}
	
	Student(int id){
		this.id = id;
	}
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
	
	Student(int id, String name, int age){
		this.id = id;
		this.name = name;
		this.age = age;
	}
	
	void print(){
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}
class Demo{
	public static void main(String[] args){
		Student s1 = new Student();
		Student s2 = new Student(1002);
		Student s3 = new Student(1002,"Sithum");
		Student s4 = new Student(1002,"Sithum",19);
		
		s1.print();
		System.out.println("");
		s2.print();
		System.out.println("");
		s3.print();
		System.out.println("");
		s4.print();
	}
}*/

//=======================activity=========================

/*class Box{
	int length;
	int width;
	int height;
	
	Box(){
		
	}
	
	Box(int length, int width, int height){
		this.length = length;
		this.width = width;
		this.height = height;
	}
	
	Box(int length){
		this.length = length;
		width = 1;
		height = 1;
	}
	
	void printvolume(){
		System.out.println("Volume : " + length*width*height);
	}
}

class Demo{
	public static void main(String[] args){
		Box b1 = new Box();
		Box b2 = new Box(10,5,3);
		Box b3 = new Box(20);
		
		b1.printvolume();
		System.out.println("");
		b2.printvolume();
		System.out.println("");
		b3.printvolume();
	}
}*/

/*class Student{
	Student(){
		System.out.println("Constroctor 1.....");
	}
	
	Student(int id){
		this();
		System.out.println("Constroctor 2....");
	}
}

class Demo{
	public static void main(String[] args){
		Student s1 = new Student(1001);
		
	}
} */

/*class Student{
	int id;
	String name;
	int age;
	
	Student(){
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(age + "\n");
	}
	
	Student(int id, String name, int age){
		this();
		this.id = id;
		this.name = name;
		this.age = age;
		
		System.out.println(id);
		System.out.println(name);
		System.out.println(age);
	}
}

class Demo{
	public static void main(String[] args){
		Student s1 = new Student(1001, "Shenal", 19);
	}
}*/

//=======================constroctor chainning=============

/*class student{
	int id;
	String name;
	int age;
	
	student(){
		this(0);
		System.out.println("1");
	}
	
	student(int id){
		this(id,"unknown");
		System.out.println("2");
	}
	
	student(int id,String name){
		this(id,name,0);
		System.out.println("3");
	}
	
	student(int id, String name, int age){
		this.id = id;
		this.name = name;
		this.age = age;
		System.out.println("4");
		

	}
}

class Demo{
	public static void main(String[] args){
		student s1 = new student();
	}
}*/

//==================Encapsulation==========================

/*class Student{
	private Integer age;
	
	public Integer getAge(){
		return age;
	}
	
	public void setAge(Integer age){
		
		if(age >= 0){
			this.age = age;
		}
	}
}

class Demo{
	public static void main(String[] args){
		Student s1 = new Student();
		
		s1.setAge(20);
		
		System.out.println(s1.getAge());
	}
}*/

//=================Activity=====================

/*class BankAccount{
	private int accountNumber;
	private String name;
	private double balance;
	
	public void setAccountNumber(int accountNumber){
		this.accountNumber = accountNumber;
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public void setBallance(double balance){
		this.balance = balance;
	}
	
	public int getAccountNumber(){
		return accountNumber;
	}
	
	public String getName(){
		return name;
	}
	
	public double getBallance(){
		return balance;
	}
}

class Demo{
	public static void main(String[] args){
		BankAccount account = new BankAccount();
		
		account.setAccountNumber(1001);
		account.setName("Shenal");
		account.setBallance(50000);
		
		System.out.println(account.getAccountNumber());
		System.out.println(account.getName());
		System.out.println(account.getBallance());
	}
}*/


/*class Student{
	int id;
	String name = "Shenal";
		
	static String Campus = "icet";
	static final String petName = "Puffy";
	

	static void print(){
		//System.out.println(s1.name);
		System.out.println(petName);
		System.out.println(Campus);
	}
}

class Demo{
	public static void main(String[] args){
		Student s1 = new Student();
		Student s2 = new Student();
		Student s3 = new Student();
		
		Student.Campus = "Sliit";
		
		System.out.println(Student.Campus);
		System.out.println(Student.name);
		System.out.println(s1.Campus);
		
		s1.print();
	}
}*/


/*class Student {
    String name;
}

class Demo{
	public static void main(String[] args){
		   Student s1 = null;

	s1.name = "Shenal";

	Student s2 = s1;

	s2.name = "Sithum";

	System.out.println(s1.name);
	System.out.println(s2.name);
	}
}*/


//========================object array=====================

/*class Student{
	String name;
	

}
class Demo{
	public static void main(String[] args){

		Student[] student = new Student[3];
		
		student[0] = new Student();
		student[1] = new Student();
		student[2] = new Student();
		
		student[0].name = "Sithum";
		student[1].name = "Shenal";
		student[2].name = "Nisal";
		
		System.out.println(student[0].name);
		System.out.println(student[1].name);
		System.out.println(student[2].name);
	}
}*/


/*class Student{
	int id;
	String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
}
class Demo{
	public static void main(String[] args){

		Student[] student = new Student[3];
		
		student[0] = new Student(1,"Shenal");
		student[1] = new Student(2,"Sithum");
		student[2] = new Student(3,"Nisal");
		
		student[0].name = "Bihandu";
		
		for(int i=0; i<student.length; i++){
			System.out.println(student[i].name);
			System.out.println(student[i].id);
		}
		
		for(Student students : student){
			System.out.println(students.name);
			System.out.println(students.id);
		}
	}
}*/


/*class Student{
	int id;
	String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
}

class Demo{
	public static void main(String[] args){
		Student[] student = new Student[3];
		
		student[0] = new Student(1001,"Shenal");
		student[1] = new Student(1002,"Sithum");
		student[2] = new Student(1003,"Nisal");
		
		int SearchId = 1002;
		boolean found = false ;
		
		for(int i=0; i<student.length; i++){
			if(student[i] != null && student[i].id == SearchId){
				System.out.println("Student found...");
				System.out.println(student[i].name);
				
				found = true;
				break;
			}
		}
		if(!found){
			System.out.println("Student not found");
		}
	}
}*/


/*class Student{
	int id;
	String name;
	
	Student(int id, String name){
		this.id = id;
		this.name = name;
	}
}

class Demo{
	public static void main(String[] args){
		Student[] student = new Student[3];
		
		student[0] = new Student(1001,"Shenal");
		student[1] = new Student(1002,"Sithum");
		student[2] = new Student(1003,"Nisal");
		
		int SearchId = 1002;
		
		for(int i=0; i<student.length; i++){
			if(student[i] != null && student[i].id == SearchId){
				student[i].name = "Sithum Nimsara";
				System.out.println(student[i].name);
				break;
			}
		}
	}
}*/


//============Array List==================================

/*import java.util.ArrayList;
class Demo{
	public static void main(String[] args){
		ArrayList<String> names = new ArrayList<>();
		
		names.add("Shenal");
		names.add("Sithum");
		names.add("Nisal");
		
		names.set(0, "Shenal mihisara");
		System.out.println(names.get(0));
		System.out.println(names.remove(2));
		//System.out.println(names.get(2));
		System.out.println(names.size());
	}
}*/



//==============Java Swing aplication======================

/*import javax.swing.*;
import java.awt.event.*;
class Demo{
	public static void main(String[] args){
		
		JFrame frame = new JFrame("My First Swing app");
		
		JLabel label = new JLabel("Hello Java swing");
		frame.add(label);
		
		JButton button = new JButton("cilck me");
		button.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e){
				JOptionPane.showMessageDialog(frame, "Hello bro!");
			}
		});
		
		frame.add(button);
		
		frame.setSize(400,300);
		
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		 
		frame.setLocationRelativeTo(null);
		
		frame.setVisible(true);
	}
}*/

/*import javax.swing.*;
import java.awt.*;

class Demo{
	public static void main(String[] args){
		JFrame frame = new JFrame("Name Entry App");
		frame.setSize(300,400);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setLocationRelativeTo(null);
		
		JPanel panel = new JPanel();
		panel.setLayout(new FlowLayout());
		
		JLabel lable = new JLabel("Enter Your Name");
		
		JTextField 	nameField = new JTextField(15);
		
		JButton button = new JButton("Submith");
		
		JLabel resultLabele = new JLabel("");
		
		button.addActionListener(e ->{
				String name = nameField.getText();
				
				resultLabele.setText("Welcome " + name + "!");
			});
			
		panel.add(lable);
		panel.add(nameField);
		panel.add(button);
		panel.add(resultLabele);
		
		frame.add(panel);
		frame.setVisible(true);
	}
}*/

// import javax.swing.*;
// import java.awt.*;
// class Demo{
// 	public static void main(String[] args){
// 		JFrame frame = new JFrame("My Aplication");
// 		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
// 		frame.setLocationRelativeTo(null);
// 		frame.setSize(300,400);
		
// 		CardLayout cardLayout = new CardLayout();
// 		JPanel mainPanel = new JPanel(cardLayout);
		
// 		//---------------login page-------------------
		
// 		JPanel loginPanel = new JPanel(new FlowLayout());
		
// 		JLabel lable = new JLabel("Welcome! Enter Your name");
// 		JTextField nameField = new JTextField(18);
// 		JButton loginBtn = new JButton("Login");
		
// 		loginPanel.add(lable);
// 		loginPanel.add(nameField);
// 		loginPanel.add(loginBtn);
		
// 		//---------------home-------------------------
		
// 		JPanel homePanel = new JPanel(new FlowLayout());
		
// 		JLabel welcomeLbl = new JLabel("Welcome Home Lable");
// 		JLabel welcomeLable = new JLabel();
// 		JButton logoutButton = new JButton("Logout");
		
// 		homePanel.add(welcomeLbl);
// 		homePanel.add(welcomeLable);
// 		homePanel.add(logoutButton);
		
// 		mainPanel.add(loginPanel, "Login");
// 		mainPanel.add(homePanel, "Home");
		
// 		//loginbtn
		
// 		loginBtn.addActionListener(e -> {
// 				String name = nameField.getText().trim();
				
// 				if(name.isEmpty()){
// 					JOptionPane.showMessageDialog(frame, "Pleas enter your name");
// 				}else{
// 					welcomeLable.setText("Welcome " + name + " !");
// 					cardLayout.show(mainPanel, "Home");
// 				}
// 			});
			
// 			logoutButton.addActionListener(e -> {
// 					cardLayout.show(mainPanel, "Login");
// 				});
		
// 		frame.add(mainPanel);
// 		frame.setVisible(true);
// 	}
// }


// =====================inheritance==========================

// class Animal{
// 	String name = "Dog";

// 	void eat(){
// 		System.out.println("Dog Is Eating");
// 	}
// }

// class Dog extends Animal{
// 	void bark(){
// 		System.out.println("Dog Is Barking");
// 	}
// }

// public class Demo {
// 	public static void main(String[] args) {
// 		Dog dog = new Dog();
		
// 		System.out.println(dog.name);
// 		dog.eat();
// 		dog.bark();
// 	}	
// }

/*class Person {

    private String name;
    String email;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    void printDetails() {

        System.out.println("name : " + name);
        System.out.println("email : " + email);
    }

}

class Student extends Person {

    String studentId;

    void print() {
        System.out.println(getName() + " is Studying");
    }
}

public class Demo {

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setName("Shenal");
        s1.email = "shenalmihisara@example.com";
        s1.studentId = "S001";

        s1.printDetails();
        System.out.println("Id : " + s1.studentId);
        s1.print();
    }

}*/

/*class Person{

	String name = "Shenal";

    Person() {
		System.out.println("person Constructor");
	}
	
}

class Student extends Person{

    Student() {
		System.out.println("student constructor");
    }
}

class Demo{
	public static void main(String[] args) {
		Student s1 = new Student();

		System.out.println(s1.name);
	}
}*/

// class Person{

// 	String name;

//     Person(String name) {

// 		this.name = name;
// 		System.out.println(name);
//     }

// }
// class Student extends Person{

//     Student(String name) {
// 		super(name);
// 		System.out.println("Studen Constroctor");
//     }

// }
// class Teachers extends Person{

//     Teachers(String name) {
//         super(name);
//     }

// }
// class Demo{
// 	public static void main(String[] args) {
// 		System.out.println(new Student("Shenal").name);
// 	}
// }






// class Animal{
// 	String name = "Animal";

// 	void printAnimal(){
// 		System.out.println("this is animal");
// 	}
// }

// class Dog extends Animal{
// 	String name = "Dog";

// 	void PrintName() {
// 		super.printAnimal();
// 		System.out.println(super.name);
// 		System.out.println(name);
// 	}
// }

// class Demo{
// 	public static void main(String[] args) {
// 		Dog d = new Dog();
// 		d.PrintName();

// 	}
// }




// class Animal{

// 	void makeSound(){
// 		System.out.println("Animal make a sound");
// 	}
// }

// class Dog extends Animal{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Dog barking");
// 	}
// }

// class Cat extends Animal{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Cat meaw");
// 	}
// }

// class Demo{
// 	public static void main(String[] args) {
// 		Animal a = new Animal();
// 		Animal d = new Dog();
// 		Animal c = new Cat();

// 		a.makeSound();
// 		d.makeSound();
// 		c.makeSound();
// 	}
// }





// class Animal{

// 	void makeSound(){
// 		System.out.println("Animals are make sound");
// 	}
// }

// class Dog extends Animal{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Dog is barking");
// 	}

// 	void eat(){
// 		System.out.println("Dog is eating");
// 	}
// }

// class Demo{
// 	public static void main(String[] args) {
// 		Animal animal = new Dog();

// 		animal.makeSound();
// 		animal.eat();
// 	}
// }





// class Animal{

// 	void makeSound(){
// 		System.out.println("Animals are make sound");
// 	}
// }

// class Dog extends Animal{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Dog is barking");
// 	}
// }

// class Pitbull extends Dog{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Pitbull is barking too");
// 	}
// }

// class sheped extends Dog{
// 	@Override 
// 	void makeSound(){
// 		System.out.println("Sheperd barking too");
// 	}
// }

// class Demo{
// 	public static void main(String[] args) {
// 		Animal a = new Dog();
// 		Dog b = new Pitbull();
// 		Dog c = new sheped();

// 		a.makeSound();
// 		b.makeSound();
// 		c.makeSound();
// 	}
// }


// ---------------exercise----------------------

// class Person {

//     String name;
//     int age;

//     void displayPersonDetails() {
//         System.out.println("Student Details");
//         System.out.println("name : " + name);
//         System.out.println("age : " + age);
//     }
// }

// class Student extends Person {

//     String studentId;

//     void study() {
//         System.out.println("student Id : " + studentId);
// 		System.out.println(name + " Is a Student");
//     }
// }

// class Demo {

//     public static void main(String[] args) {
//         Student student = new Student();

//         student.name = "Shenal";
//         student.age = 19;
//         student.studentId = "S001";

//         student.displayPersonDetails();
//         student.study();
//     }
// }



//---------------------------------------------------------

// class Animal {

//     void makeSound() {
//         System.out.println("Animal make a sound");
//     }
// }

// class Dog extends Animal {

//     @Override
//     void makeSound() {
//         System.out.println("Dog is Barking");
//     }
// }

// class Demo {

//     public static void main(String[] args) {
//         Dog dog = new Dog();

//         dog.makeSound();
//     }
// }


//---------------------------------------------------------------

// class Animal {

//     Animal() {
//         System.out.println("Animal make sound");
//     }
// }

// class Dog extends Animal {

//     Dog() {
//         System.out.println("Dog is barking");
//     }
// }

// class Cat extends Animal {

//     Cat() {
//         System.out.println("Cat is meow");
//     }
// }

// class Demo {

//     public static void main(String[] args) {
//         Cat cat = new Cat();
//         Dog dog = new Dog();
//     }
// }


// -------------------------------------------------------------


// class Person {

//     Person(String name, int age) {
//         System.out.println(name + " - " + age);
//     }
// }

// class Student extends Person {

//     Student(String name, int age) {
		 

//         super(name, age);

//         System.out.println("Student constructor");
//     }
// }

// class Demo {

//     public static void main(String[] args) {
//         Student student = new Student("Shenal", 19);
//     }
// }

//---------------------------------------------------------------


// ==============================Polymorphism================================


// class Animal{
// 	void makeSound(){
// 		System.out.println("Animal make a sound");
// 	}
// }

// class Dog extends Animal{

// 	void makeSound(){
// 		System.out.println("Dog make a sound");
// 	} 
// }

// class Cat extends Animal{
// 	void makeSound(){
// 		System.out.println("Cat make a sound");
// 	}
// }

// class Demo {
// 	public static void main(String[] args) {
// 		Animal dog = new Dog();
// 		Animal cat = new Cat();

// 		dog.makeSound();
// 		cat.makeSound();
// 	}
	
// }


// class Animal {
//     void eat() {
//         System.out.println("Animal eating");
//     }

//     void sleep() {
//         System.out.println("Animal sleeping");
//     }
// }

// class Dog extends Animal {
//     @Override
//     void eat() {
//         System.out.println("Dog eating");
//     }

//     void bark() {
//         System.out.println("Dog barking");
//     }
// }

// class Demo {
//     public static void main(String[] args) {

//         Animal animal = new Dog();

//         animal.eat();
//         animal.sleep();

//         // animal.bark();
//     }
// }


// class Animal{
// 	void sound(){
// 		System.out.println("Animals make Sound");
// 	}

// 	void bark(){
// 		System.out.println("barking");
// 	}
// }

// class Dog extends Animal{
// 	@Override 
// 	void sound(){
// 		System.out.println("Dog is make sound");
// 	}
// }

// public class Demo {
// 	public static void main(String[] args) {
// 		Animal animal = new Dog();

// 		animal.sound();

// 		if (animal instanceof Dog) {
// 			Dog dog1 = (Dog) animal;
			
// 			dog1.bark();
// 		} else {
// 			System.out.println("not found");
// 		}

// 	}
	
// }




// ---------------Compile-time Polymorphism---------------------------

// methode overloading

//==exaple 1==

// class Calculator{
// 	int add(int a, int b){
// 		return a+b;
// 	}
// 	int add(int a, int b, int c){
// 		return a+b+c;
// 	}
// 	double add(double a, double b){
// 		return a+b;
// 	}
// }
// public class Demo {
// 	public static void main(String[] args) {
		
// 		Calculator calculator = new Calculator();

// 		System.out.println(calculator.add(10, 20));
// 		System.out.println(calculator.add(10, 20, 30));
// 		System.out.println(calculator.add(10.5, 20.5));
// 	}
// }

// ==exaple 2==

// class Student{
// 	void Display(int id){
// 		System.out.println("Student Id : " + id);
// 	}

// 	void Display(String name){
// 		System.out.println("Student Name : " + name);
// 	}

// 	void Display(int id, String name){
// 		System.out.println("Student Id : " + id);
// 		System.out.println("Student Name : " + name);
// 	}
// }
// public class Demo {
// 	public static void main(String[] args) {
// 		Student student = new Student();
		
// 		student.Display(101);
// 		student.Display("Shenal");
// 		student.Display(102, "Mihisara");
// 	}
// }




// ---------------run-time Polymorphism---------------------------


// class Animal {

//     void sound() {
//         System.out.println("Animal makes a sound");
//     }
// }

// class Dog extends Animal {

//     @Override
//     void sound() {
//         System.out.println("Dog barks");
//     }
// }

// public class Main {

//     public static void main(String[] args) {

//         Animal animal = new Dog();

//         animal.sound();
//     }
// }


class Vehicle {

    void start() {
        System.out.println("Vehicle is starting");
    }
}
class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car is starting");
    }
}
class Bike extends Vehicle {

    @Override
    void start() {
        System.out.println("Bike is starting");
    }
}

public class Main {

    public static void main(String[] args) {

        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();
        Vehicle v3 = new Vehicle();

        v1.start();
        v2.start();
        v3.start();
    }
}