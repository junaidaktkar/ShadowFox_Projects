package com.shadowfoxbeginner;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

interface ContactMenu{
	public void addContact();
	public void updateContact();
	public void viewContact();
	public void deleteContact();
	public void searchContact();
	public void callHistory();
	
}

class ContactImplementation implements ContactMenu{
	private HashMap<String,String> contacts=new HashMap<>();
    private ArrayList<String> names=new ArrayList<>(contacts.values());
	Calling call=new Calling();
	
	Scanner sc=new Scanner(System.in);	
//	private String number;
//	private String name;
	
	@Override
	public void addContact() {
		System.out.println("======ADD CONTACT=======");
		String number;
		while(true){
			System.out.print("Enter Contact Number : ");
			number=sc.nextLine().trim();
			if(contacts.containsKey(number)) {
				System.out.println("Number Already Exists! ");
				continue;
			}
			if(number.length()!=10 || !number.matches("\\d{10}")) {
				System.out.println("❌ Invaild Number! Number must contain 10 digit integer");
				continue;
			}
			System.out.print("Enter Contact Name : ");
			String name=sc.nextLine().trim();
			contacts.put(number, name);
			System.out.println("Want to Add More ? y/n");
			char check=sc.nextLine().charAt(0);
			if(check=='y' ||check=='Y') {
				continue;
			}
			System.out.println("\n☑️ Contact Added Successfully !\n");
			break;
		}
		
	}


	@Override
	public void updateContact() {
		
		System.out.println("\n==========Update Contact========== ");
		System.out.println("===Total "+contacts.size()+" Contacts===");
		if(!contacts.isEmpty())
		for(Map.Entry<String, String> map :contacts.entrySet()) {
			System.out.println(map.getKey()+"\n"+map.getValue()+"\n");
		}else {
			System.out.println("!OOPs EMPTY ADD CONTACTS ");
		}
		while(true) {
			
			System.out.print("Enter Number :");
			String number=sc.nextLine();
			if(number.length()!=10 || !number.matches("\\d{10}")) {
				System.out.println("❌ Invaild Number! Number must contain 10 digit integer");
				continue;
			}

			System.out.print("Enter Name :");
			String oldName=sc.nextLine();
			if(contacts.containsValue(oldName) && contacts.containsKey(number)) {
				System.out.print("Enter New Number :");
				String newNumber=sc.nextLine();
				if(newNumber.length()!=10 || !newNumber.matches("\\d{10}")) {
					System.out.println("❌ Invaild Number! Number must contain 10 digit integer");
					continue;
				}
				System.out.print("Enter New Name :");
				String newName=sc.nextLine();
				contacts.remove(number);
				contacts.put(newNumber,newName);
				System.out.println("☑️ Contact Updated");
				
			}else {
				System.out.println("❌ Contact Not found Provide Correct Details");
				continue;
			}
			break;
		}
		
	}

	@Override
	public void viewContact() {
		System.out.println("=======Contacts=======");
		System.out.println("===Total "+contacts.size()+" Contacts===");
		
		if(!contacts.isEmpty()) {
			System.err.println(" Names     Numbers");
			for(Map.Entry<String, String> map :contacts.entrySet()) {
				System.out.println(map.getValue()+"   "+" "+map.getKey());
				
			}
		}else {
				System.out.println("!OOPs EMPTY ADD CONTACTS ");
				return;
			}
		
		String number;
		
		while(true){
			System.out.print("\nEnter Number To Call : ");
			number=sc.nextLine().trim();
			if(number.length()!=10 || !number.matches("\\d{10}")) {
				System.out.println("❌ Invaild Number! Number must contain 10 digit integer");
				continue;
			}
			if(contacts.containsKey(number) || contacts.containsValue(number)) {
				call.calling(number, contacts.get(number));
			}else {
				System.out.println("❌ Number doesn't exists");
				continue;
			}
			break;
		}
		
	}

	@Override
	public void deleteContact() {
		System.out.println("=======Delete Contact======");
		System.out.println("===Total "+contacts.size()+" Contacts===");
		
		if(!contacts.isEmpty()) {
			System.err.println(" Names     Numbers");
			for(Map.Entry<String, String> map :contacts.entrySet()) {
				System.out.println(map.getValue()+"   "+" "+map.getKey());
				
			}
		}else {
				System.out.println("!OOPs EMPTY ADD CONTACTS ");
				return;
			}
		System.out.println("Enter name OR Number to delete");
		System.out.print("Enter :");
		String NumOrName=sc.nextLine();
		if(contacts.containsKey(NumOrName) || contacts.containsValue(NumOrName)) {
		for(Map.Entry<String, String> map: contacts.entrySet()) {
			if(NumOrName.charAt(0)>='1' && NumOrName.charAt(0)<='9' && contacts.containsKey(NumOrName)) {
				contacts.remove(map.getKey());
				System.out.println("Contact Deleted Successfully !"+map.getKey()+" : "+map.getValue());
				break;
			}
			else {
				if(map.getValue().equals(NumOrName)) {
					contacts.remove(map.getKey());
					System.out.println("☑️ Contact Deleted Successfully !"+map.getKey()+" : "+map.getValue());
					break;
				}
			}
		  }
		}else {
			System.out.println("❌ Contact Not Found");
		}
		
	}

	@Override
	public void searchContact() {
		System.out.println("\n========Search Contact=======\n");
		System.out.print("Enter Number or Name: ");
		String numOrName=sc.nextLine();
		if(numOrName.charAt(0)>=48 && numOrName.charAt(0)<=57 ) {
			char []userNumber=numOrName.toCharArray();
			int count=0;
			boolean mainSt=false;
			for (Map.Entry<String, String> s : contacts.entrySet()) {
				boolean status=false;
				char number[]=s.getKey().toCharArray();
				for (int i = 0; i < userNumber.length; i++) {
					char ch=userNumber[i];
					if(ch==number[i]) {
						status=true;
					}else {
						status=false;
						break;
					}
				}
				if(status) {
				System.out.println(s.getValue() +" : "+s.getKey());
				count++;
				System.out.println("Total "+ count +" Contact found\n");
				mainSt=true;
				break;
				}else {
					mainSt=false;
				}
			}
			if(!mainSt) {
				System.out.println("======NO CONTACT AVAILABLE======\n");
			}
		}else {
//			numOrName.charAt(0)>=65 && numOrName.charAt(0)<=90 || numOrName.charAt(0)>=97 && numOrName.charAt(0)<=122 
			char []userName=numOrName.toLowerCase().toCharArray();
			int count=0;
			boolean mainSt=false;
			for (Map.Entry<String, String> s : contacts.entrySet()) {
				boolean status=false;
				char number[]=s.getValue().toLowerCase().toCharArray();
				for (int i = 0; i < userName.length; i++) {
					char ch=userName[i];
					if(ch==number[i]) {
						status=true;
					}else {
						status=false;
						break;
					}
				}
				if(status) {
				System.out.println(s.getValue() +" : "+s.getKey());
				count++;
				System.out.println("Total "+ count +" Contats found\n");
				mainSt=true;
				break;
				}else {
					mainSt=false;
				}
			}
			if(!mainSt) {
				System.out.println("======NO CONTACT AVAILABLE======\n");
			}
			
		}
		
	}

	@Override
	public void callHistory() {
		call.viewCallHistory();
	}
	
}

class Calling{
	private Stack <String > callHistory=new Stack <String>();
	
	private String number;
	private String name;
	
	public void calling(String number,String name)  {
		this.name=name;
		this.number=number;
		System.out.println("   "+name);
		System.out.println("   "+number);
		
		LocalDateTime date=LocalDateTime.now();
		DateTimeFormatter formatDate=DateTimeFormatter.ofPattern("dd-MM-yyyy, hh:mm:ss");
		String dateTime=date.format(formatDate);
		String history="Outgoing call :\n"+"👨‍🦰 Name: "+name+" | 📞Number: "+number+"| ⏰DateTime :"+dateTime;
		callHistory.push(history);
		
		System.err.print("   📞 Ringing");
		for(int i=0;i<5;i++) {
			try{
				Thread.sleep(700);
			}catch(Exception e) {
				e.toString();
			}
			System.err.print(".");
		}
		System.out.println("\n📞 Call Disconnected due to network issue\n");
	}
	
	public Stack<String> getCallHistory(){
		return this.callHistory;
	}
	
	public void viewCallHistory() {
		if(!callHistory.isEmpty()) {
			while (!callHistory.isEmpty()) {
				System.out.println(callHistory.pop());
			}
		}else {
			System.out.println("❌ OOPS History is empty!");
		}
	}
}


public class ContactManagementSys {
	public static void main(String[] args) {
		System.out.println("========CONTACT MENU==========\n");
		
		ContactImplementation ci=new ContactImplementation();
		
		boolean status=true;
		while(status) {
			System.out.println("1.Add Contact"
					+"\n2.Update Contact"
					+"\n3.View Contact"
					+"\n4.Delete Contact"
					+"\n5.Search Contact"
					+"\n6.Contact History"
					+"\n7.Exit"
					+"\n\nEnter Your Choice : ");
			
			Scanner sc=new Scanner(System.in);
			int choice =0;
			try {
				 choice =sc.nextInt();
			}catch(Exception e) {
				e.toString();
			}
			switch(choice) {
			case 1 -> ci.addContact();
			case 2 -> ci.updateContact();
			case 3 -> ci.viewContact();
			case 4 -> ci.deleteContact();
			case 5 -> ci.searchContact();
			case 6 -> ci.callHistory();
			case 7 -> status= false;
			default -> System.out.println("❌ Invalid Choice");
			}
			
		}
		
	}
}








