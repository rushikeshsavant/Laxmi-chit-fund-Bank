
public class Customer {
	private String name;
	private String address;
	private String email;
	private long contact;
	private long adhar;
	private String pan;
	private double bal;
	private int pin;
	private static String ifscCode="LCF00123";
	private long accountNum;
	
	Customer(){
		super();
	}
	 Customer(String name, String address, String email, long contact, long adhar, String pan, double bal,
			int pin) {
		super();
		this.name = name;
		this.address = address;
		this.email = email;
		this.contact = contact;
		this.adhar = adhar;
		this.pan = pan;
		this.bal = bal;
		this.pin = pin;
		this.accountNum=(long)(Math.random()*100000000000l);
	}

	 public String getName() {
		 return this.name;
	 }
	public void setName(String newName) {
		this.name=newName;
	}
	
	 public String getadress() {
		 return this.address;
	 }
	public void setAddress(String newAdd) {
		this.address=newAdd;
	}
	
	 public String getEmail() {
		 return this.email;
	 }
	public void setEmail(String newEmail) {
		this.email=newEmail;
	}
	
	 public long getContact() {
		 return this.contact;
	 }
	public void setContact(long newContact) {
		this.contact=newContact;
	}
	
	public long getAdhar() {
		return this.adhar;
	}
	
	public String getPan() {
		return this.pan;
	}
	
	public double getBalance() {
		return this.bal;
	}
	public void setBalance(double newBalance) {
		this.bal=newBalance;
	}
	
	public void getIFSCODE() {
		System.out.println(ifscCode);
	}
	
	public long getAccountNum() {
		return this.accountNum;
	}
	
	public int getPin() {
		return this.pin;
	}
	public void setPin(int newPin) {
		this.pin=newPin;
	}
}
