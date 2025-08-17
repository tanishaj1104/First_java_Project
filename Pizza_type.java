
import java.util.*;
public class Pizza_type {
	Scanner sc=new Scanner(System.in);
	protected int price;
	int OPizzaPrice;
     protected String total_amount;
	protected static boolean veg ;
	protected boolean isExtraCheese=true;
	protected boolean isExtraToppings=false;
	protected boolean isTakeaway=false;
	protected int ExtraCheesePrice=100,ExtraToppingsPrice=150,TakeAwayPrice=20;
	//Delux pizza--Already loaded with extra cheese and extra toppings
	//Delux Non-veg pizza--already loaded with extra cheese & extra toppings
	public Pizza_type(Boolean veg)
	{
		{
			this.veg=veg;
		
		if(this.veg)
		{
			this.price=300;
		}
		else
		{
			this.price=400;
		}
		OPizzaPrice=this.price;
			
		//System.out.println("Otherwise its nonveg");
	}
	}
	
	public void ExtraCheeseAdd()
	{
		System.out.println("Extra cheese needed");
		char ch= sc.next().charAt(0);
		
		
		switch(ch)
		{
			case('y'):
				isExtraCheese=true;
			    this.price += ExtraCheesePrice;
			    break;
			case('n'):
				isExtraCheese=false;
			    break;
			
		}
		
	}
	public void ExtraToppingsAdd()
	{
		System.out.println("Extra Toppings needed");
		char ch=sc.next().charAt(0);
		switch(ch)
		{
			case('y'):
				isExtraToppings=true;
			    this.price += ExtraToppingsPrice;
			    break;
			case('n'):
				isExtraToppings=false;
			    break;
		
		}
		
		
	}
	public void Takeaway()
	{
		System.out.println("Want Takeway");
		char ch=Character.toLowerCase(sc.next().charAt(0));
		switch(ch)
		{
		case('y'):
			isTakeaway=true;
		    this.price += TakeAwayPrice;
		    break;
		case('n'):
			isTakeaway=false;
		    break;
	
	    }
	}
		
	public void generateBill()
	{
		System.out.println("Pizza:"+OPizzaPrice);
	    
		if(isExtraCheese)
		{
			total_amount += "Extra Cheese:" +ExtraCheesePrice+"\n";
		}
		if(isExtraToppings)
		{
			total_amount +="Extra Toppings :" +ExtraToppingsPrice+"\n";
		}
		if(isTakeaway)
		{
			total_amount +="Take away :"+TakeAwayPrice+"\n";
		}
		total_amount +="\nTotal amount:"+this.price+"\n";
		System.out.println(total_amount);
		System.out.println("");
		
		}


	
}

















