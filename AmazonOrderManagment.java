package com.lab.Nit;
import java.util.Scanner;


class Order{
	protected String customerName="gyb";
	protected String orderId;
	protected double orderAmount;
	public static final String PLATFORM_NAME ="Amazon";
	Order(String customerName,String orderId,double orderAmount){
		this.setName(customerName);
		setorderId(orderId);
		setOrderAmount(orderAmount);
	}
	
	public void setName(String customerName) {
		if(customerName.isEmpty()) {
			System.out.println("Customer name cannot be empty");
			System.exit(0);
		}
		else {
			this.customerName=customerName;
			
		}
	}
	
	public void setorderId(String orderId) {
		if(orderId.isEmpty()) {
			System.out.println(" Order ID cannot be empty");
			System.exit(0);
		}
		else {
			this.orderId=orderId;
		}
	}
		
	public void setOrderAmount(double orderAmount) {
		if(orderAmount>0.0) {
		this.orderAmount = orderAmount;
		}
		else {
			System.out.println("Order amount cannot be negative");
		}
	}
	public void processOrder() {
		System.out.println("Order is Accpeted");
	}
	
	public void displayDetails() {
		System.out.println("Customer Name: "+customerName+"\nOrder Id: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform name: "+PLATFORM_NAME);
	}
}
	





class StandardOrder extends Order{
		protected double shippingCharge = 50.0;
		StandardOrder(String customerName,String orderId,double orderAmount){
			super(customerName,orderId,orderAmount);
		}
	    
		@Override
		public void displayDetails() {
			
			System.out.println("Customer Name: "+customerName+"\nOrder Id: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform name: "+PLATFORM_NAME);
		}
		public void processOrder() {
			double amount = orderAmount + shippingCharge;
			System.out.println("Final Standard Order Amount (with shipping): "+amount);
		}
	}
	class PrimeOrder extends Order{
		protected double discountRate = 10.0; // 10% discount
		
		PrimeOrder(String customerName,String orderId,double orderAmount){
			super(customerName,orderId,orderAmount);
		}
		
		@Override
		public void displayDetails() {
			System.out.println("Customer Name: "+customerName+"\nOrder Id: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform name: "+PLATFORM_NAME);
		}
		
		public void processOrder() {
			double amount = orderAmount-(orderAmount * discountRate / 100) ;
			System.out.println("Final Prime Order Amount (after 10% discount):  Rs"+amount);
		}
	}
	
	class InternationalOrder extends Order{
		protected double customsDuty = 18.0; // 18% customs duty
		protected double internationalShipping = 250.0;
		
		InternationalOrder(String customerName,String orderId,double orderAmount){
			super(customerName,orderId,orderAmount);
		}
		
		@Override
		public void displayDetails() {
			System.out.println("Customer Name: "+customerName+"\nOrder Id: "+orderId+"\nOrder Amount: "+orderAmount+"\nPlatform name: "+PLATFORM_NAME);
		}
		double amount = orderAmount + (orderAmount * customsDuty / 100) + internationalShipping;
		public void processOrder() {
			if(amount>1000) {
			System.out.println("Final Prime Order Amount (after 10% discount):  Rs"+amount);
			}
			else {
				System.out.println("International orders must be above Rs 1000.");
			}
		}
			
	}
	


public class AmazonOrderManagment {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Order Type You want to place:-\n1:---Standard Order\n2:---Prime Order\n3:---International Order");
		int orderType = Integer.parseInt(sc.nextLine());
		if(orderType<=3) {
			System.out.println("Enter Customer Name: ");
			String customerName =sc.nextLine();
			System.out.println("Enter Order ID: ");
			String orderId = sc.next();
			System.out.println("Enter Order Amount: ");
			double orderAmount = sc.nextDouble();			
			System.out.println();
			switch(orderType) {
			case 1:StandardOrder standardorder = new StandardOrder(customerName, orderId, orderAmount);
			standardorder.displayDetails();
			standardorder.processOrder();
			break;
			case 2:PrimeOrder primeorder = new PrimeOrder(customerName, orderId, orderAmount);
			primeorder.displayDetails();
			primeorder.processOrder();
			break;
			case 3:InternationalOrder international = new InternationalOrder(customerName, orderId, orderAmount);
			international.displayDetails();
			international.processOrder();
			break;
			}
		}
		
		
		

	}

}
