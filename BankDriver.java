import java.util.ArrayList;
import java.util.Scanner;
public class BankDriver {
	static Customer cust;
	static ArrayList<String> statement=new ArrayList<>();
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		for(;;) {
			System.out.println();
			System.out.println(" ***WELCOME***");
			System.out.println("LAXMI CHIT FUND");
			System.out.println();
			System.out.println("1.Existing User");
			System.out.println("2.New Account");
			System.out.println();
			System.out.println("Enter an option");
			
			int opt=sc.nextInt();
			
			switch(opt) {
			case 1:login(sc);
			       break;
			case 2:creatAccount(sc);
			       break;
			default:{
				System.out.println();
				break;
			}
			}
			
		}
	}
	public static void login(Scanner sc) {
		
		if(cust==null) {
			System.out.println("Create Your Account First");
			return;
		}
		System.out.println("LOGIN");
		System.out.println();
		
		for(int i=3;i>=1;i++) {
			System.out.println("Phone:");
			long userPhone=sc.nextLong();
			
			System.out.println("Pin:");
			int userPin=sc.nextInt();
			
			if(userPin==cust.getPin()) {
				homePage(sc);
			}else {
				System.out.println("INVALID PIN");
				System.out.println("Attempts left: "+(i-1));
			}
		}
		System.out.println("Your Account Blocked for 24 hours");
		System.exit(0);
	}
	
	
	public static void creatAccount(Scanner sc) {
		System.out.println();
		System.out.println(" CREATE ACCOUNT");
		System.out.println();
		sc.nextLine();
		System.out.println("Name");
		String name=sc.nextLine();
		
		System.out.println("Email");
		String email=sc.next();
		sc.nextLine();
		
		System.out.println("Address");
		String address=sc.nextLine();
		
		System.out.println("Contact");
		long contact=sc.nextLong();
		
		System.out.println("Adhar Number");
		long adhar=sc.nextLong();
		
		System.out.println("Pan Number");
		String pan=sc.next();
		
		System.out.println("Deposit Amount");
		double amount=sc.nextDouble();
		statement.add("Deposit:"+amount+" Account Creation");
		
		System.out.println("Pin");
		int pin=sc.nextInt();
		
		cust=new Customer(name,address,email,contact,adhar,pan,amount,
			pin);
		
		System.out.println("Account Created Successfully");
	}
	public static void homePage(Scanner sc) {
		for(;;) {
			System.out.println();
			System.out.println("  HOME PAGE");
			System.out.println();
			System.out.println("1.Deposit Amount");
			System.out.println("2.Withdrow Amount");
			System.out.println("3.Check Balance");
			System.out.println("4.Statement");
			System.out.println("5.Edit Profile");
			System.out.println("6.Logout");
			System.out.println();
			
			System.out.println("Enter an option");
			int opt=sc.nextInt();
			System.out.println();
			
			switch(opt) {
			case 1:depositAmount(sc);break;
			case 2:withdrowAmount(sc);break;
			case 3:checkBalance(sc);break;
			case 4:statement();break;
			case 5:editProfile();break;
			case 6:System.out.println("Thank U Visit Again");
			       System.exit(0);
			 default :System.out.println("Invalid Option");      
			}
		}
	}
	
	public static void depositAmount(Scanner sc) {
		System.out.println("   Deposit");
		System.out.println();
		System.out.println("Amount");
		double depAmt=sc.nextDouble();
		cust.setBalance(depAmt +cust.getBalance());
		System.out.println("Amount deposited succesfully");
		statement.add("Deposit:"+depAmt);
	}
	
	public static void withdrowAmount(Scanner sc) {
		System.out.println("   WITHDROW");
		System.out.println();
		System.out.println(" Enter Amount");
		double wAmt=sc.nextDouble();
		
		System.out.println("Enter Your Pin");
		int userPin=sc.nextInt();
		
		if(userPin==cust.getPin()) {
			if(wAmt<=cust.getBalance()) {
				double newBal=cust.getBalance()-wAmt;
				cust.setBalance(newBal);
				System.out.println("Amount Debited");
				statement.add("withdrow:"+wAmt);
			}else {
				System.out.println("Insufficinet Fund");
			}
		}else {
			System.out.println("Invalid Pin");
		}
	}
	
	public static void checkBalance(Scanner sc) {
		System.out.println("   Ckeck Balance");
		System.out.println();
		System.out.println("Enter Your Pin");
		int userPin=sc.nextInt();
		
		if(userPin==cust.getPin()){
			System.out.println("Your balance is"+cust.getBalance());
		}else {
			System.out.println("Invalid Pin");
		}
	}
	
	public static void statement() {
	System.out.println("    Your Bank Statement");	
	System.out.println();
	
	for(String str:statement) {
		System.out.println(str);
	}
	System.out.println();
	System.out.println("Available balance "+cust.getBalance());
	}
	
	public static void editProfile() {
		System.out.println("  Edit Profile");
	}
	
}
