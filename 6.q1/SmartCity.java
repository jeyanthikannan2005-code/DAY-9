import java.util.Scanner;
class SmartCity
{
	public static void main(String[] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("------SMART CITY MENU------");
		System.out.println("1.Electric Bill");
		System.out.println("2.Water Bill");
		System.out.println("3.Internet Plan");
		System.out.println("4.Exit");
		System.out.print("Enter your Choice :");
		int op=sc.nextInt();
		if(op==1)
		{
			int bill;
			System.out.print("Enter the Unit value used :");
			int units=sc.nextInt();
			if(units<=100)
			{
				bill=units*2;
				System.out.println("Electric bill for "+units+" unit is "+bill+" Rupees");	
			}
			else if((units>=101) && (units<=300))
			{
				bill=units*3;
				System.out.println("Electric bill for "+units+" unit is "+bill+" Rupees");	
			}
			else if(units>=300)
			{
				bill=units*5;
				System.out.println("Electric bill for "+units+" unit is "+bill+" Rupees");	
			}
			else
			{
			System.out.println("Your Option is not available");
			}
			
		}
		else if(op==2)
		{
			System.out.println("House Types");
			System.out.println("1.Apartment");
			System.out.println("2.Individual House");
			System.out.print("Enter your House Type :");
			int type=sc.nextInt();
			if(type==1)
			{
				System.out.println("Monthly charge=rupees 300");	
			}
			else if(type==2) 
			{
				System.out.println("Monthly charge=rupees 500");	
			}
			else
			{
			System.out.println("Your Option is not available");
			}
			
		}
		else if(op==3)
		{
			System.out.println("Internet Plan");
			System.out.println("1.Basic plan");
			System.out.println("2.Standard Plan");
			System.out.println("3.Premium Plan");
			System.out.print("Enter plan choice :");
			int plan=sc.nextInt();
			if(plan==1)
			{
				System.out.println("Basic Plan cost is rupees 399");
			}
			else if(plan==2)
			{
				System.out.println("Standard Plan cost is rupees 699");
			}
			else if(plan==3)
			{
				System.out.println("Premium Plan cost is rupees 999");
			}
			else
			{
			System.out.println("Your Option is not available");
			}
		}
		else if(op==4)
		{
			System.out.println("Thank you for using Smart City Utility System");
		}
		else
		{
			System.out.println("Your Option is not available");
		}
	}
}
		
		