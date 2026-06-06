package ArrayList;
//import java.util.*;
/*public class FirstA{
  public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<>();
	//Add
	list.add(3);
	list.add(7);
	list.add(18);
	System.out.println("list"+list);
	//insert
	list.add(1,15);
	System.out.println("updated list"+list);
	// get
	System.out.println("element at index 2:"+list.get(2));
	//update
	list.set(2,100);
	//remove 
	list.remove(1);
	System.out.println(list);
	//size
	System.out.println("size="+list.size());
	//loop
	for(int num : list) {
		System.out.println(num);
	}
}
}*/


//String ArrayList//
//Add elements//

/*public class FirstA{
	public static void main (String[] aargs) {
		ArrayList<String> fruits=new ArrayList<>();
		fruits.add("apple ");
		fruits.add("banana");
		System.out.println(fruits);
	}
}*/

//Access elements

/*public class FirstA{
	public static void main(String[] args) {
		ArrayList<Integer> numbers=new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		System.out.println(numbers.get(1));
	}
}*/

/*import java.util.*;
class student{
	int id;
	String name;
	double marks;
	// constructor
	student(int id, String name, double marks){
		//"this" keyword refers to current object 
		this.id=id;
		this.name=name;
		this.marks=marks;
		
	}
	// method to display student details
	void display() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Marks"+marks);
		
	}
}
public class FirstA{
	public static void main(String[]args) {
		//creating arraylist to store student objects
		ArrayList<student> students=new ArrayList<>();
		// adding student object into arraylist
		students.add(new student(101,"Arya",100));
		students.add(new student(102,"Aayushi",100));
		students.add(new student(103,"Krish",100));
		students.add(new student(104,"Addy",100));
		System.out.println("===========Student record========");
		//for-each loop used for traversing Arraylist
		for (student s: students) {
			//callinng display method
			s.display();
		}
	}
}*/


/*import java.util.*;
class student{
	int id;
	String name;
	double marks;
	//constructor creation
	student(int id,String name,double marks){
		//this keyword refers to the current objects
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	//method for displaying
	void display() {
		System.out.println("id:"+id);
		System.out.println("name:"+name);
		System.out.println("marks:"+marks);
		
	}
	
}
public class FirstA{
	public static void main(String[]args) {
		//initilizinig the userinput
		Scanner sc=new Scanner(System.in);
		// implementing ArrayList
		ArrayList<student> students=new  ArrayList<>();
		// asking user how many students to add
		System.out.println("enter the number of students");
		int n=sc.nextInt();
		//loop runs 'n' times
		for(int i=1;i<=n;i++) {
			System.out.println("Enenter details of the stdents:"+i);
			
			
			//taking user input for the id
			System.out.println("Enter the id:");
			int id=sc.nextInt();
			
			//clearing the buffer memory
			sc.nextLine();
			
			
			//takingg user input for the name
			System.out.println("Enter the name:");
			String name=sc.nextLine();
			
			//  taking user input for marks
			System.out.println("enter the marks:");
			double marks=sc.nextDouble();
			
			
			
			//creating student object and adding it to the Arraylist
			students.add(new student( id, name, marks));
		}
		//display section
		System.out.println("\n=======Students Record======");
		
		
		// for-each loop for traversing arraylist
		for(student s:students) {
			// calling display method
			s.display();
		}
		//closing scanner object
		sc.close();
	}
}*/


///shopping cart system
/*import java.util.*;
//product class
class product{
	String name;
	int price;
	//constructor
	product(String name,int price){
		this.name =name;
		this.price= price;
	}
	//method to display product details
	void display() {
		System.out.println(name+" ->$"+price);
	}
}
public class FirstA{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ArrayList<product> cart = new ArrayList<>();
		System.out.println("enter the number of products:");
		int n= sc.nextInt();
		sc.nextLine();
		for (int i=1;i<=n;i++) {
			System.out.println(i);
			System.out.println("enter product name");
			String name =sc.nextLine();
			System.out.println("enter product price:");
			int price = sc.nextInt();
			sc.nextLine();
			cart.add(new product( name,price ));
		}
		int total=0;
		// traversing ArrayList
		for(product p : cart) {
			p.display();
			total += p.price;
		}
		System.out.println(total);
		sc.close();
	}
}*/










///VECTOR/////

////Banking transaction 
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Vector is synchronized (thread safe)
		Vector<String> transactions = new Vector<>();
		/// Adding banking transation 
		transactions.add("Deposit $5000");
		transactions.add("withdraw $1000");
		transactions.add("transfer $2000");
		System.out.println("======Transaction History=======");
		//loop through vector
		for  (String t: transactions) {
			System.out.println(t);
		}
		// Checking the total no of transactions
		System.out.println(transactions.size());
		System.out.println(transactions.contains("deposit $5000"));
	}
}*/


////Online Exam result Management System

/*import java.util.*;
//student result class
class result{
	int roll;
	String name;
	int marks;
	// constructor
	result(int rollNo,String name, int marks){
		this.roll =roll;
		this.name= name;
		this.marks=marks;
	}
	// Display method
	void displayResult() {
		System.out.println(roll);
		System.out.println(name);
		System.out.println(marks);
		System.out.println("----------");
		
	}
}
public class FirstA{
	public static void main(String[] args) {
		//vector storing format
		Vector<result> Result=new Vector<>();
		//adding results
		Result.add(new result(1,"Arya",95));
		Result.add(new result(2,"Aayushi",100));
		Result.add(new result(3,"Addy",92));
		System.out.println("STUDENT RESULTS");
		// Display all results
		for(result r : Result) {
			r.displayResult();
		}
		// Searching topper
		int highest =0;
		String topper="";
		for(result r : Result) {
			if(r.marks>highest) {
				highest = r.marks;
				topper =r.name;
			}
		}
		System.out.println(topper);
		System.out.println(highest);
	}
}*/





////Linked List////


//Browser History System//
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//scanner object used for user input
		Scanner sc=new Scanner(System.in);
		//LinkedList stores browser history
		LinkedList<String> history =new LinkedList<>();
		//asking user how many websites to visit
		System.out.println("enter number of websites to visit");
		int n = sc.nextInt();
		//clears buffer memory
		sc.nextLine();
		
		// taking website inputs
		for(int i=1; i<=n;i++) {
			System.out.println("enter website"+i+": ");
			String website = sc.nextLine();
			// adding website into Linked list
			history.add(website);
		}
		//displaying history
		System.out.println("\n=======Browser History=======");
		for(String site : history) {
			System.out.println(site);
		}
		//back button operation
		System.out.println("\nBack button clicked.....");
		// removes last visited website
		history.removeLast();
		System.out.println("\n======updated history=======");
		for(String site : history) {
			System.out.println(site);
		}
		// current ctive website
		System.out.println("\ncurrent website:");
		System.out.println(history.getLast());
		// closing scanner
		sc.close();
	}
}*/



///music playlist Manager
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		// scanner for user input 
		Scanner sc = new Scanner(System.in);
		// linkedList
		LinkedList<String> songs= new LinkedList<>();
		//number of songs
		System.out.println("enter the number of songs: ");
		
		int n=sc.nextInt();
		sc.nextLine();
		    //add songs into playlist
		for(int i=1;i<=n;i++){
			System.out.println("enter song"+i+": ");
			String song=sc.nextLine();
			songs.add(song);
		}
		///display playlist
		System.out.println("\n====-playlist======");
		for(String song : songs) {
			System.out.println(song);
		}
		// play first song
		System.out.println("\nnow playing:");
		System.out.println(songs.getFirst());
		//remove song
		System.out.println("\n enter song name to remove: ");
		String removeSong = sc.nextLine();
		songs.remove(removeSong);
		//update playlist
		
		System.out.println("\n=====updated playlist======");
		for(String song :songs) {
			System.out.println(song);
		}
		///total songs
		System.out.println("\ntotal songs:");
		System.out.println(songs.size());
		sc.close();
		}
}*/






///STACK






//Browser back button system

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//scanner object for user input
		Scanner sc=new Scanner(System.in);
		//stack stores browser pages
		Stack<String> pages= new Stack<>();
		//numbers of websites
		System.out.println("enter number o websites to visit: ");
		int n=sc.nextInt();
		//clear buffer
		sc.nextLine();
		
		//taking websites inputs
		for(int i=1;i<=n;i++) {
			System.out.println("eenter website"+i+": ");
			String website =sc.nextLine();
			// push()inserts element at top of stack 
			pages.push(website);
					}
		//display current stack
		System.out.println("\n=====current browser stack=======");
		System.out.println(pages);
		//current active page
		System.out.println("\ncurrent active website: ");
		//peek() returns top element
		System.out.println(pages.peek());
		//back button
		System.out.println("\nback button clicked.......");
		//pop() removes top element
		pages.pop();
		//updated stack
		System.out.println("\n== updated staack===");
		System.out.println(pages);
		//current website after back
		System.out.println("\n current website:");
		System.out.println(pages.peek());
		sc.close();
	}
}*/




//undo text editor system

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//scanner object
		Scanner sc=new Scanner(System.in);
		//staack stores editor actions
		Stack<String> actions = new Stack<>();
		//number of actions
		System.out.println("enter number of action performed:");
		int n=sc.nextInt();
		sc.nextLine();
		//taking user actions
		for(int i=1;i<=n;i++) {
			System.out.println("enter action"+i+": ");
			String action=sc.nextLine();
			//push action into stck
			actions.push(action);
			
		}
		//display current actions
		System.out.println("\n =====current actions======");
		System.out.println(actions);
		//undo last action
		System.out.println("\nundoing last actions....");
		//pop() removes latest action
		String removeAction=actions.pop();
		System.out.println("removed action: "+removeAction);
		//updated action stack
		System.out.println("\n=====remaining actions=====");
		System.out.println(actions);
		//current top action
		System.out.println("\ncurrent lateest action:");
		System.out.println(actions.peek());
		sc.close();
	}
}*/



///atm  transiction history 
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Scanner object
		Scanner sc=new Scanner(System.in);
		//Stack stores atm transictions
		Stack<String> transactions=new Stack<>();
		//number of transaction
		System.out.println("enter number of transactions:");
		int n=sc.nextInt();
		sc.nextLine();
		//taking transaction inputs
		for(int i=1;i<=n;i++) {
			System.out.println("enter transaction"+i+": ");
			String transaction = sc.nextLine();
			//storing transaction in stack
			transactions.push(transaction);
		}
		//display transaction history
		System.out.println("\n=====transaction history======");
		System.out.println(transactions);
		//most recent transaction
		System.out.println("\nlatest transaction:");
		System.out.println(transactions.peek());
		//cancel last transaction
		System.out.println("\ncnceling last transaction...");
		String cancelled=transactions.pop();
		System.out.println("cancelled transaction:"+cancelled);
		// updated transaction history
		System.out.println("\n=====updated history=====");
		System.out.println(transactions);
		// check if stack is empty
		System.out.println("\n transaction history empty?");
		System.out.println(transactions.empty());
		sc.close();
	}
}*/





///Queue////




/////coustomer service system

//Queue using linkedList
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Scanner for user input
		Scanner sc=new Scanner(System.in);
		//Queue stores customer
		Queue<String> customers = new LinkedList<>();
		//number of customers
		System.out.println("enter number of customers:");
		int n=sc.nextInt();
		sc.nextLine();
		// taking customer names
		for(int i=1;i<=n;i++) {
			System.out.println("enter customer"+i+": ");
			String customer =sc.nextLine();
			//add()insert customer into queue
			customers.add(customer);
		}
		//display queue
		System.out.println("\n======customer queue======");
		System.out.println(customers);
		//serving customer
		System.out.println("\nServing customer:");
		// poll() removes front customer
		System.out.println(customers.poll());
		//updated queue
		System.out.println("\n========remaining queue=======");
		System.out.println(customers);
		//next customer
		System.out.println(customers.peek());
		sc.close();
	}
}*/




//Food dilivery order System 
//queue using link list //
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		// Scanner object
		Scanner sc =new Scanner(System.in);
		
		
		//Queue stores food oerders
		
		Queue<String> orders=new LinkedList<>();
		
		//number of orders
		System.out.println("enter the number of food orders: ");
		
		int n=sc.nextInt();
		sc.nextLine();
		
		//taking order input
		
		for(int i=1;i<=n;i++) {
			System.out.println("enter order"+i+": ");
			String order= sc.nextLine();
			
			//offer() safely inserts element
			orders.offer(order);
		}
		//display all orders
		System.out.println("\n =====food orders ======");
		System.out.println(orders);
		
		//process first order 
		System.out.println("\npreparing orders:");
		System.out.println(orders.poll());
		
		
		// remaining orders
		System.out.println("\n======== pending orders ========");
		System.out.println(orders);
		
		//total pending orders
		
		System.out.println("\npending orders count: ");
		System.out.println(orders.size());
		sc.close();
	}
}*/




//ticket boking system
//queue using linkedlist
/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		// scanner object
		Scanner sc= new Scanner(System.in);
		
		
		//queue storing
		Queue<String> passengers=new LinkedList<>();
		
		//number of pasengers
		
		System.out.println("enter the number of pasengers: ");
		int n=sc.nextInt();
		sc.nextLine();
		
		// taking passing inputs
		
		for(int i=1;i<=n;i++) {
			System.out.println("enter passengers"+i+": ");
			String passenger =sc.nextLine();
			passengers.add(passenger);
			
		}
		
		//display bookimg queue
		
		System.out.println("\n======= booking queue =======");
		
		System.out.println(passengers);
		
		// book first passenger ticket
		System.out.println("\n booking ticket for:");
		System.out.println(passengers.remove());
		
		//updated queue
		System.out.println("\n ====remaining passengers=======");
		System.out.println(passengers);
		
		//check empty
		
		System.out.println("\n is queue empty?");
		
		System.out.println(passengers.isEmpty());
		sc.close();
	}
}*/






////////PRIORITY QUEUE ///////////

//// PRIORITY QUEUE serves the HIGHEST PRIORITY FIRST 
//used in 
//1= emergency systems
//2=schedulers
//3=operting system
//4=airline boarding


////HOSPITAL EMERGENCY SYSTEM





/*import java.util.*;
public class FirstA{
	
	public static void main(String[] args) {
		
		
		//Scanner object
		Scanner sc=new Scanner(System.in);
		
		////MAX PRIORITY QUEUE
		PriorityQueue<Integer> emergencyQueue=new PriorityQueue<>(Collections.reverseOrder());
		
		//NUMBER OF PATIENTS
		
		System.out.println("enter  number of patents: ");
		
		int n=sc.nextInt();
		
		//TAKING EMERGENCY LEVELS
		
		for(int i=1;i<=n;i++) {
			System.out.println(
					"enter emergency level for patents"+i+": ");
			int level=sc.nextInt();
			// add() inserts priority
			emergencyQueue.add(level);
			
		}
		
		//DISPLAY PRIORITY
		System.out.println("\n====== emergency priorities=======");
		System.out.println(emergencyQueue);
		
		
		//SERVE HIGHEST PRIORITY
		
		System.out.println("\nserving highest emergency:  ");
		System.out.println(emergencyQueue.poll());
		
		
		//REMAINING PATIENTS
		
		System.out.println("\n====remaining priorities======");
		System.out.println(emergencyQueue);
		sc.close();
		
	}
}*/




//   ARRAYDEQUE   //
/* array deque works as
 * queue
 * stack
 * very fast implementation
 */


//////// METRO STATION SYSTEM/////////

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		
		
		//SCANNER OBJECT//
		
		Scanner sc=new Scanner(System.in);
		
		//ArrayDeque stores passengers  
		ArrayDeque<String> passengers=new ArrayDeque<>();
		
		
		//NUMBER OF PASSENGERS
		
		
		System.out.println("ENTER THE NUMBER OF PASSENGERS:");
		int n=sc.nextInt();
		sc.nextLine();
		
		// ADD PASSENGERS
		
		
		for(int i=1;i<=n;i++) {
			System.out.println("enter passengers"+i+": ");
			String name =sc.nextLine();
			
			//add last() inserts at REAR
			passengers.addLast(name);
			
		}
		
		
		//DISPLAY PASSENGERS
		
		System.out.println("\n===== PASSENGER QUEUE========");
		
		System.out.println(passengers);
		
		
		//PASSEGER ENTERS METRO
		System.out.println("\npassenger entered metro");
		
		//removeFirst() removes front
		System.out.println(passengers.removeFirst());
		
		//UPDATED QUEUE
		
		
		System.out.println("\n======remaining passengers=======");
		
		System.out.println(passengers);
		
		//NEXT PASSENGERS//
		System.out.println( "\n"+passengers.peekFirst());
		sc.close();
		
	}
}*/




////SET INTERFACE IN JAVA 

/*
 * set is used when
 * DUPLICATE VALUED ARE NOT ALLOWED
 * it stores 
 * unique elements
 * unordered or ordered data
 * fast searching
 */


//HASHSET//

//WHY HASHSET ?
// it is used when duplicates must not exist.

/*
 * used for 
 * gmail
 * usernames
 * phone numbers
 */


//EMAIL REGESTRATION SYSTEM//


/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		// Scanner object for user input
		Scanner sc=new Scanner(System.in);
		
		
		//hashset stores unique emails
		HashSet<String> emails = new HashSet<>();
		
		
		///NUMBEER OF EMAILS///
		
		
		System.out.println("enter number of emails: ");
		int n=sc.nextInt();
		sc.nextLine();
		
		//TAKING EMAIL INPUTS
		for(int i=1;i<=n;i++) {
			System.out.println("enter email"+i+": ");
			String email=sc.nextLine();
			
			
			//add() inserts unique email
			emails.add(email);
			
			
		}
		//DISPLAY UNIQUE EMAILS
		
		System.out.println("\n======REGISTERED EMAILS ===========");
		System.out.println(emails);
		
		///CHECK EMAIL EXISTENCE
		System.out.println("\nenter email to search:");
	String searchEmail=sc.nextLine();
	
	// contains() checks exestence
	if(emails.contains(searchEmail)) {
		System.out.println("email Already registered");
	}else {
		System.out.println("email not found");
	}
	//TOTAL UNIQUE EMAIL
	
	System.out.println("\nTotal unique emails:"+emails.size());
	sc.close();
	}
}*/




//duplicate product detector 

/*import java.util.*;
public class FirestA{
	public static void main(String[] args) {
		//Scanner object
		Scanner sc=new Scanner(System.in);
		
		//HashSet stores unique products
		HashSet<String> products=new HashSet<>();
		
		
		//NUMBER OF PRODUCTS
		
		
		System.out.println("enter number of products:");
		int n=sc.nextInt();
		sc.nextLine();
		
		//TAKING PRODUCT INPUTS
		for(int i=1;i<=n;i++) {
			System.out.println("enter product"+i+": ");
			String product =sc.nextLine();
			
			products.add(product);
			
		}
		//DISPLAY PRODUCTS
		
		System.out.println("\n======UNIQUE PRODUCTS=====");
		System.out.println(products);
		
		//TOTAL PRODUCTS
		System.out.println("\ntotal unique products:"+products.size());
		sc.close();
	}
}*/



////LINKEDHASHSET
//INSERTION ORDER

//RECENTLY WATCHED VIDEOS

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Scanner object
		Scanner sc=new Scanner(System.in);
		
		//LINKEDHASHSET  maintain order
		LinkedHashSet<String> videos=new LinkedHashSet<>();
		
		//NUMBER OF VIDEOS
		System.out.println("enter the number of videos watched: ");
		int n=sc.nextInt();
		sc.nextLine();
		
		//TAKING VIDEOS INPUTS
		
		for(int i=1;i<=n;i++) {
			System.out.println("enter video"+i+": ");
			String video=sc.nextLine();
			videos.add(video);
		}
		//DISPLAY WATCH HISTORY
		System.out.println("\n=========watch history=====");
		System.out.println(videos);
		sc.close();
	}
}*/





/////TreeSet/////
//sorts elements

//Student Marks Ranking

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Scanner object
		Scanner sc=new Scanner(System.in);
		//TreeSet automatically sorts marks
		TreeSet<Integer> marks=new TreeSet<>();
		
		//NUMBER OF STUDENTS
		
		System.out.println("ENTER NUMBER OF STUDENTS: ");
		int n= sc.nextInt();
		
		//TAKING MAARK INPUTS
		
		for(int i=1;i<=n;i++) {
			System.out.println("enter marks of student"+i+": ");
			int m=sc.nextInt();
			marks.add(m);
			
		}
		
		//DISPLAY SORTED MARKS
		System.out.println("\n======SORTED MARKS======");
	System.out.println("\n=========SORTED MRKS=========");
	System.out.println(marks);
	//HIGHEST MARKKS
	System.out.println("\nHighest Marks:");
	// last() returns highest element
	System.out.println(marks.last());
	//LOWEST MARKS
	System.out.println("\nLowest Marks:");
	//first() return smallest element
	System.out.println(marks.first());
	sc.close();
	}
}*/




//ENUMSET//
//ENUM SET only works with enum types
//very fast and memory efficient.

////	DAY SCHEDULER	///////
/*import java.util.*;
//enum represents fixed constants
enum days{
	MONDAY,
	TUESDAY,
	WEDNESDAY,
	THURSDAY,
	FRIDAY,
	SATURDAY,
	SUNDAY
}
public class FirstA{
	public static void main(String[] args) {
		//enumSet stores enum values
		EnumSet<days> workingDays = EnumSet.range(days.MONDAY,days.FRIDAY );
		
		//DISPLAY WORKING DAYS//
		System.out.println("========WORKING DAYS=========");
		System.out.println(workingDays);
		
		
		
		//WEEKEND CHECK//
		
		System.out.println("\nContains Sunday?");
		System.out.println(workingDays.contains(days.SUNDAY));
		
	}
}*/





///HASHMAP////
//Banking System//
//why hashmap?
/*
 * account lookup
 * fast searching 
 * customer databases
 */

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		// Scanner object
		Scanner sc= new Scanner(System.in);
		//hashmap stores :
		//Account  Number -> Balance 
		HashMap<Integer, Double> accounts = new HashMap<>();
		//Number Of Accounts
		System.out.println("Enter number of accounts:");
		int n= sc.nextInt();
		//Taking Account Inputs
		for(int i=1;i<=n;i++) {
			System.out.println("\nenter account number: ");
			int accNo =sc.nextInt();
			System.out.println("enter balance: ");
			double balance =sc.nextDouble();
			//put() insert key-value pair
			accounts.put(accNo,balance);
		}
		
		//Display All Accounts
		
		System.out.println("\n=====ACCOUNT DETAILS==========");
		System.out.println(accounts);
		
		//SEARCH ACCOUNT
		
		System.out.println("\nEnter account number to search:");
		int search =sc.nextInt();
		
		// containsKey() checks existence
		if(accounts.containsKey(search)) {
			System.out.println("balance:"+accounts.get(search));
		}else {
			System.out.println("Account Not Found");
		}
		sc.close();
	}
}*/



    
//// Employee dataabase//

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		//Scanner object
		 Scanner sc=new Scanner(System.in);
		 //Employee ID -> Employee Name
		 HashMap<Integer,String> employees=new HashMap<>();
		 
		 //NUMBER OF EMPLOYEES 
		 System.out.println("enter number of employees:");
		 int n=sc.nextInt();
		 sc.nextLine();
		 
		 //TAKING EMPLOUEE INPUTS
		 
		 for(int i=1;i<=n;i++) {
			 System.out.println("\nenter employee id:");
			 int id=sc.nextInt();
			 sc.nextLine();
			 System.out.println("enter employee name:");
			 String name= sc.nextLine();
			 employees.put(id,name);
			 
		 }
		 //DISPLAY DATABASE
		 System.out.println("\n=====Employee DATABASE========");
		 System.out.println(employees);
		 
		 //DISPLAY ALL IDS 
		 System.out.println("\nEmployee id:");
		 System.out.println(employees.keySet());
		 //		DISPLAY ALL NAMES
		 
		 System.out.println("\nemployee names:");
		 System.out.println(employees.values());
		 sc.close();
		 }
}*/








//product inventory System//
/*import java.util.*;
public class FirstA{
	
	public static void main(String[] args) {
		
		
		
		// Scanner object//
		
		Scanner sc=new Scanner(System.in);
		
		//Product -> quantity//
		HashMap<String,Integer> inventory=new HashMap<>();
	
		
		//NUMBER OF PRODUCTS//
		
		System.out.println("enter the number of products:");
		int n=sc.nextInt();
		sc.nextLine();
		
		//TAKING PRODUCT INPUTS//
		
		for(int i=1;i<=n;i++) {
			System.out.println("\nenter product names: ");
			String product =sc.nextLine();
			
			System.out.println("enter the quantity");
			int quantity=sc.nextInt();
			sc.nextLine();
			inventory.put(product, quantity);
		}
		
		//DISPLAY INVENTORY//
		System.out.println("\n=======INVENTORY========");
		System.out.println(inventory);
		
		//SEARCH PRODUCT//
		
		System.out.println("\nenter product to search: ");
		String search =sc.nextLine();
		if(inventory.containsKey(search)) {
			System.out.println("quantity"+inventory.get(search));
		}else {
			System.err.println("product not found");
		}
		sc.close();
	}
}
*/




/// LINKEDHASHMAP //

// this maintains insertion order

//// TRANSACTION HISTORY //

/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		
		
		// Scanner object //
		Scanner sc=new Scanner(System.in);
		
		//TRANSACTION ID -> TRANSACTION
		LinkedHashMap<Integer,String> history=new LinkedHashMap<>();
		
		
		//NUMBER OF TRANSACTIONS //
		
		System.out.println("enter number of transactions: ");
		int n=sc.nextInt();
		sc.nextLine();
		
		
		//TAKING TRANSACTION INPUTS //
		
		for(int i=1;i<=n;i++) {
			System.out.println("\nenter transaction id: ");
			int id=sc.nextInt();
			sc.nextLine();
			System.out.println("enter transaction details");
			String details =sc.nextLine();
			history.put(id, details);
			
		}
		
		//DISPLAY HISTORY //
		
		System.out.println("\n=======transaction history ========");
		System.out.println(history);
		sc.close();
	}
}*/





// TREEMAP //

//Automatically sorts keys //

//Student rank system //


/*import java.util.*;
public class FirstA{
	public static void main(String[] args) {
		
		
		//Scanner object  //
		
		Scanner sc=new Scanner(System.in);
		
		// Rank -> Student Name
		TreeMap<Integer,String> ranks=new TreeMap<>();
		
		
		
		// NUMBER OF STUDENTS //
		
		System.out.println("enter number of students: ");
		int n=sc.nextInt();
		sc.nextLine();
		
		//TAKING STUDENT INPUTS //
		
		for(int i=1;i<=n;i++) {
			System.out.println("\nenter Rank: ");
			int Rank=sc.nextInt();
			sc.nextLine();
			System.out.println("enter student name: ");
			String name=sc.nextLine();
			ranks.put(rank,name);
		}
		
		//DISPLAY SORTED RANKS //
		System.out.println("\n=====SORTED RANKS======");
		System.out.println(ranks);
		
		
		//TOP RANKER //
		System.out.println("\n top Ranker: ");
		System.out.println(ranks.firstEntry());
		sc.close();
	}
}*/





