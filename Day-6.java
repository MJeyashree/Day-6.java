
import arithmetic.Operations;
import stringutils.StrText;
import travel.booking.Ticket;
import travel.user.User;
/*                                       Day-6 Assignment Questions:
1.Illustrate the concept-Encapsulation with the Payment Gateway System.[The class should encapsulate private data members such as transaction ID, payer name, 
payee name, amount, payment method, and transaction status. Provide appropriate public getter and setter methods to access and modify these details securely. 
Also include a method to display the transaction summary.]
2. Create a Java application that demonstrates the use of user-defined packages by organising classes based on their functionality:
--- arithmetic: This package should include a class that defines methods to perform the following operations on two numbers:
a. Addition
b. Subtraction
c. Multiplication
d. Division
e. Modulo
--- stringutils: This package should include a class that defines methods for;
a. Concatenating two strings
b. Reversing a string
c. Finding the length of a string
In your main class (outside those packages), import the above packages and demonstrate the usage of all the methods.
3. Design a class`Employee with private data members: employee ID, name, designation, department, and monthly salary. Use proper getter and setter methods to 
access and update these fields. Add a method to calculate and return the annual salary of the employee.
4. Design a travel booking system using two packages:`travel.booking – includes a class`Ticket with ticket ID, destination, and fare.`travel.user – includes a 
class`User with user details and a method to book a ticket.Illustrate accessing ticket data from within the user class.
5. Design a class named`BankAccount that uses the concept of encapsulation. The class should have the following private data members: account number, account 
holder name, and balance. Provide public getter and setter methods to access and modify these fields. Also, include a method to deposit and withdraw amount 
ensuring that the balance cannot go negative.  */

/*1.Illustrate the concept-Encapsulation with the Payment Gateway System.[The class should encapsulate private data members such as transaction ID, payer name, 
payee name, amount, payment method, and transaction status. Provide appropriate public getter and setter methods to access and modify these details securely. 
Also include a method to display the transaction summary.] */

class PaymentGateway{
	private long transactionId;
	private String payerName;
	private String payeeName;
	private double amount;
	private String paymentMethod;
	private String transactionStatus;
    public PaymentGateway(long transactionId ,String payerName , String payeeName , double amount , String paymentMethod , String transactionStatus){
		this.transactionId = transactionId;
	    this.payerName = payerName;
	    this.payeeName = payeeName;
	    this.amount = amount;
	    this.paymentMethod = paymentMethod;
	    this.transactionStatus = transactionStatus;
	}
	public long getTransactionId(){
		return transactionId;
	}
	public void setTransactionId(long transactionId){
		this.transactionId = transactionId;
	}
	public String getPayerName(){
		return payerName;
	}
	public void setPayerName(String payerName){
		this.payerName = payerName;
	}
	public String getPayeeName(){
		return payeeName;
	}
	public void setPayeeName(String payeeName){
		this.payeeName = payeeName;
	}
	public double getAmount(){
		return amount;
	}
	public void setAmount(double amount){
		this.amount = amount;
	}
	public String getPaymentMethod(){
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod){
		this.paymentMethod = paymentMethod;
	}
	public String getTransactionStatus(){
		return transactionStatus;
	}
	public void setTransactionStatus(String transactionStatus){
		this.transactionStatus = transactionStatus;
	}
	public void display(){
		System.out.println(" \t\t  Transaction History ");
		System.out.println(" \t\t  ******************* ");
		System.out.println("\t Transaction ID : " + transactionId);
		System.out.println("\t Payer Name : " + payerName);
		System.out.println("\t Payee Name : " + payeeName);
		System.out.println("\t Amount : " + amount);
		System.out.println("\t Payment Method : " + paymentMethod);
		System.out.println("\t Transaction Status : " +transactionStatus);
	}
}
class Main{
	public static void main(String[] args){
		PaymentGateway bank=new PaymentGateway(2533111,"jeya","Sri",25000,"Net-Banking","Successfull");
		bank.display();
	}
}
                      // OUTPUT
   /*             Transaction History
                  *******************
         Transaction ID : 2533111
         Payer Name : jeya
         Payee Name : Sri
         Amount : 25000.0
         Payment Method : Net-Banking
         Transaction Status : Successfull */
    //=====================================================================================================================

/* 2. Create a Java application that demonstrates the use of user-defined packages by organising classes based on their functionality:
--- arithmetic: This package should include a class that defines methods to perform the following operations on two numbers:
a. Addition
b. Subtraction
c. Multiplication
d. Division
e. Modulo
--- stringutils: This package should include a class that defines methods for:
a. Concatenating two strings
b. Reversing a string
c. Finding the length of a string
In your main class (outside those packages), import the above packages and demonstrate the usage of all the methods. */

class MathOperations{
	public static void main(String[] args){
		Operations calc=new Operations();
		int a = 150;
		int b = 50;
		System.out.println("The Sum of Addition is : " + calc.addSum(a,b));
		System.out.println("The Sum of Subtraction is : " + calc.subSum(a,b));
		System.out.println("The Sum of Multiplication is : " + calc.multiplySum(a,b));
		System.out.println("The Sum of Division is : " + calc.divSum(a,b));
		System.out.println("The Sum of Modular is : " + calc.moduloSum(a,b));
		
		StrText txt = new StrText();
		String str1="Sindhu";
		String str2="Mohan";
		String name="Jeyasri";
		String word = "CSindhuNandhu";
		
		System.out.println("Conatenating of Two String is : " + txt.concateStr(str1,str2));
		System.out.println("The Reversed String is : " + txt.revStr(name));
		System.out.println("The Length of the String is : " + txt.FindLen(word));
	}
}
                // // OUTPUT
/* The Sum of Addition is : 200
The Sum of Subtraction is : 100
The Sum of Multiplication is : 7500.0
The Sum of Division is : 3.0
The Sum of Modular is : 0.0
Conatenating of Two String is : SindhuMohan
The Reversed String is : irsayeJ
The Length of the String is : 13 */

   //================================================================================================================


/* 3. Design a class`Employee with private data members: employee ID, name, designation, department, and monthly salary. Use proper getter and 
setter methods to access and update these fields. Add a method to calculate and return the annual salary of the employee. */

class Employee{
	private long employeeId;
	private String name;
	private String designation;
	private String departMent;
	private double monthlySalary;
    public Employee(long employeeId, String name, String designation, String departMent , double monthlySalary){
		this.employeeId=employeeId;
	    this.name=name;
	    this.designation=designation;
	    this.departMent=departMent;
	    this.monthlySalary=monthlySalary;
    }
    public long getEmployeeId(){
		return employeeId;
    }
    public void setEmployeeId(long employeeId){
		this.employeeId=employeeId;
    }
	public String getName(){
		return name;
    }
	public void setName(String name){
		this.name=name;
    }
	public String getDesignation(){
		return designation;
    }
	public void setDesignation(String designation){
		this.designation=designation;
    }
    public String getDepartMent(){
		return departMent;
    }
    public void setDepartMent(String departMent){
		this.departMent=departMent;
    }
    public double getMonthlySalary(){
		return monthlySalary;
    }
    public void setMonthlySalary(double monthlySalary){
		this.monthlySalary=monthlySalary;
    }
	public double getAnualSalary(){
		return monthlySalary * 12;
    }
    void display(){
		System.out.println("Employee ID : " + employeeId);
	    System.out.println("Name of the Employee : " + name);
	    System.out.println("Designation : " + designation);
	    System.out.println("Employee's Department : " + departMent);
        System.out.println("Employee Salary : " + monthlySalary);	
		System.out.println("Employee's Annual Income : " + getAnualSalary());	
    }
}
class EmployeeMain{
	public static void main(String[] args){
		Employee data = new Employee(12311008,"Jeya","Software Developer","Information Technology",45000);
		data.display();
	}
}
          // OUTPUT
    /* Employee ID : 12311008
Name of the Employee : Jeya
Designation : Software Developer
Employee's Department : Information Technology
Employee Salary : 45000.0
Employee's Annual Income : 540000.0 */

   // ==================================================================================================

/* 4. Design a travel booking system using two packages:`travel.booking – includes a class`Ticket with ticket ID, destination, and fare.
`travel.user – includes a class`User with user details and a method to book a ticket.Illustrate accessing ticket data from within the user 
class. */

class TicketBooking{
	public static void main(String[] args){
		User user = new User("Nandhini",25,"Female");
		user.displayUser();
		Ticket t = new Ticket("IR345679","Munar",5000.00);
		t.displayTicket();
	}
}

/* OUTPUT 
 ***********
 C:\Users\ELCOT\Desktop\myGit\java>javac PaymentGateway.java

C:\Users\ELCOT\Desktop\myGit\java>java TicketBooking

User Name : Nandhini
Age : 25
Gender : Female
Ticket ID : IR345679
Destination : Munar
Fare : 5000.0
*/

  //==================================================================================
  

/*5.Design a class named`BankAccount that uses the concept of encapsulation. The class should have the following private data members: 
account number, account holder name, and balance. Provide public getter and setter methods to access and modify these fields. Also, include a 
method to deposit and withdraw amount ensuring that the balance cannot go negative.*/

class BankAccount{
	private String accountNumber;
	private String accountHolderName;
	private double balance;
	public BankAccount(String accountNumber,String accountHolderName,double initialBalance){
		this.accountNumber=accountNumber;
		this.accountHolderName=accountHolderName;
		if(initialBalance >= 0){
			this.balance = initialBalance;
		}else{
			System.out.println("Initial Balance Cannot be Negative.Sets to Zero");
		    this.balance=0;
		}
	}
	public void setAccountNumber(String accountNumber){
		this.accountNumber=accountNumber;
	}
	public String getAccountNumber(){
		return accountNumber;
	}
	public void setAccountHolderName(String accountHolderName){
		this.accountHolderName=accountHolderName;
	}
	public String getAccountHolderName(){
		return accountHolderName;
	}
	public void deposit(double amount){
		if(amount > 0){
			balance += amount;
			System.out.println("	Deposited : " + amount);
		}else{
			System.out.println("	Deposit amount must be Positive, Can't go Negative..");
		}
	}
	public void withdraw(double amount){
		if(amount > 0){
			if(amount <= balance){
				balance-=amount;
				System.out.println("	Withdraw : " + amount);
			}else{
				System.out.println("	Insufficient Balance");
			}
		}else{
			System.out.println("	Withdrawel amount must be positive, Can't go negative...");
		}
	}
	public void displayAccountInfo(){
		System.out.println("		Account History");
		System.out.println("		===============");
		System.out.println("	Account Number : " + accountNumber);
		System.out.println("	Account Holder Name : " + accountHolderName);
		System.out.println("	Balance : " + balance);
		
	}
	public static void main(String[] args){
		BankAccount ba = new BankAccount("123456" , "Jeyashree" , 5000.0);
		ba.displayAccountInfo();
		ba.deposit(1900);
		ba.withdraw(2070);
		ba.withdraw(8740);
	}
}


                 // OUTPUT
   /*           Account History
                ===============
        Account Number : 123456
        Account Holder Name : Jeyashree
        Balance : 5000.0
        Deposited : 1900.0
        Withdraw : 2070.0
        Insufficient Balance
 */
 
  // =======================================================================================


























