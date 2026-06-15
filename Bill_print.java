import java.util.*;
class Bill_print{
	public static void main(String args[]){
		System.out.println("\n================================================================================== \n");
		System.out.println("__          __  _                            _          _ __  __            _");
		System.out.println("\\ \\        / / | |                          | |        (_)  \\/  |          | |");
		System.out.println(" \\ \\  /\\  / /__| | ___ ___  _ __ ___   ___  | |_ ___    _| \\  / | __ _ _ __| |_");
		System.out.println("  \\ \\/  \\/ / _ \\ |/ __/ _ \\| '_ '_  \\ / _ \\ | __/ _ \\  | | |\\/| |/ _' | '__| __|");
		System.out.println("   \\  /\\  /  __/ | (_| (_) | | | | | |  __/ | || ( ) | | | |  | | (_| | |  | |_");
		System.out.println("    \\/  \\/ \\___|_|\\___\\___/|_| |_| |_|\\___| \\___\\___/  |_|_|  |_|\\__,_|_|   \\__| \n");
		System.out.println("\n================================================================================== \n");
		
		Scanner input = new Scanner(System.in); 
 
		System.out.print("Enter Customer Phone number: ");  
		String phone_num = input.nextLine(); 
		
		System.out.print("Enter Customer Name: ");  
		String name = input.nextLine(); 
		
		System.out.println("\n================================================================================== \n");
		
		System.out.print("Basmathi Qty(Kg) -  ");  
		int basmathi_qty = input.nextInt(); 
		
		System.out.print("Dhal Qty(Kg) -  ");  
		int dhal_qty = input.nextInt(); 
		
		System.out.print("Sugar Qty(Kg) -  ");   
		int sugar_qty = input.nextInt(); 
		
		System.out.print("Higland Qty(Kg) -  ");   
		int higland_qty = input.nextInt();
		
		System.out.print("Yoghurt Qty(Kg) -  ");   
		int yoghurt_qty = input.nextInt(); 
		
		System.out.print("Flour Qty(Kg) -  ");   
		int flour_qty = input.nextInt(); 
		
		System.out.print("Soap Qty(Kg) -  ");   
		int soap_qty = input.nextInt(); 
		
		
		double  basmathi_unitprice = 250.00;
		double  dhal_unitprice = 180.00;
		double  sugar_unitprice = 150.00;
		double  higland_unitprice = 1200.00;
		double  yoghurt_unitprice = 50.00;
		double  flour_unitprice = 120.00;
		double  soap_unitprice = 160.00;
		
		double basmathi_price = basmathi_qty*basmathi_unitprice;
		double dhal_price = dhal_qty*dhal_unitprice;
		double sugar_price = sugar_qty*sugar_unitprice;
		double higland_price = higland_qty*higland_unitprice;
		double yoghurt_price = yoghurt_qty*yoghurt_unitprice;
		double flour_price = flour_qty*flour_unitprice;
		double soap_price = soap_qty*soap_unitprice;
		
		double total = basmathi_price+dhal_price+sugar_price+higland_price+yoghurt_price+flour_price+soap_price;
		double discount = total * 0.1;
		double price = total - discount;
		
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.println("|                 _   __   __           _____ _______              |"); 
		System.out.println("|                (_) |  \\ /  |    /\\   |  __ \\__   __|             |");
		System.out.println("|                 _  | \\   / |   /  \\  | |__) | | |                |");
		System.out.println("|                | | | |\\ /| |  / /\\ \\ |  _  /  | |                |");
		System.out.println("|                | | | |   | | / ____ \\| | \\ \\  | |                |");
		System.out.println("|                |_| |_|   |_|/_/    \\_\\_|  \\_\\ |_|                |");
		System.out.println("|                     225,Galle Road,Panadura.                     |");
		System.out.println("|                                                                  |");
		System.out.println("+------------------------------------------------------------------+");
		System.out.printf("|%28s :%-36s| \n","#Tel",phone_num);
		System.out.printf("|%28s :%-36s| \n","#Name",name);
		System.out.println("+--------------+------------+------------------+-------------------+");
		System.out.println("|              |    QTY     |     Unit Price   |         Price     |");
		System.out.println("+--------------+------------+------------------+-------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Basmathi" , basmathi_qty, basmathi_unitprice, basmathi_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Dhal" , dhal_qty, dhal_unitprice, dhal_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Sugar" , sugar_qty, sugar_unitprice, sugar_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Higland" , higland_qty, higland_unitprice, higland_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#yoghurt" , yoghurt_qty, yoghurt_unitprice, yoghurt_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Flour" , flour_qty, flour_unitprice, flour_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|   %-9s  |    %-8d|      %-11.2f|       %-13.2f|","#Soap" , soap_qty, soap_unitprice, soap_price);
		System.out.println("\n+------------------------------------------------------------------+");
		System.out.printf("|                           | %-16s|    %-16.2f|","Total",total);
		System.out.println("\n+---------------------------+-----------------+---------------------+");
		System.out.printf("|                           | %-16s|    %-16.2f|","Discount(10%%)",discount);
		System.out.println("\n+---------------------------+-----------------+---------------------+");
		System.out.printf("|                           | %-16s|    %-16.2f|","Price",price);
		System.out.println("\n+------------------------------------------------------------------+");
		
		System.out.print("\nEnter Customer Cash amount : ");
		int cash = input.nextInt();
		int net_amount = (int) (price);
		int change = cash-net_amount;
		
				
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-9s  |   %9d|","Net Amount", net_amount);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s  |   %9d|","Cash", cash);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s  |   %9d|","Change ", change);
		System.out.println("\n+---------------------------+");	
		
		
		
		
		int rs5000 = change / 5000;
		change = change % 5000;
		
		int rs2000 = change / 2000;
		change = change % 2000;
		
		int rs1000 = change / 1000;
		change = change % 1000;
		
		int rs500 = change / 500;
		change = change % 500;
		
		int rs100 = change / 100;
		change = change % 100;
		
		int rs50 = change / 50;
		change = change % 50;
		
		int rs20 = change / 20;
		change = change % 20;

		int rs10 = change / 10;
		change = change % 10;
		
		int rs5 = change / 5;
		change = change % 5;
		
		int rs2 = change / 2;
		int rs1 = change % 2;
		
		int notes = rs5000 + rs2000 + rs1000 + rs500 + rs100 + rs50 + rs20;
		int coins = rs10 + rs5 + rs2 + rs1;
		
		
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10s |","Value", "No");
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 5000", rs5000);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 2000", rs2000);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 1000", rs1000);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 500", rs500);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 100", rs100);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 50", rs50);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 20", rs20);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 10", rs10);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 5", rs5);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 2", rs2);
		System.out.println("\n+---------------------------+");
		System.out.printf("|  %-10s |  %-10d |","Rs 1", rs1);
		System.out.println("\n+---------------------------+");
		
		System.out.printf("| %-10s | %-10d  |","No of Notes", notes);
		System.out.println("\n+---------------------------+");
		
		System.out.printf("| %-10s | %-10d  |","No of Coins", coins);
		System.out.println("\n+---------------------------+");

		System.out.println("\n-----------------------------------");
		System.out.println("  THANK YOU FOR SHOPPING WITH US  ");
		System.out.println("-----------------------------------");
		
	}
}
