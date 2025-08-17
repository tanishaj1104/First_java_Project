public class Delux_type extends Pizza_type
{

private boolean Delux_Veg;
private int price;

public Delux_type(boolean Delux_Veg) {
	super(veg);  // Assuming PizzaType has a constructor that takes a boolean
	this.Delux_Veg = Delux_Veg;
	
	if (this.Delux_Veg) {
		this.price = 550;
		// Price includes extra cheese = 100 and extra toppings = 150 + veg pizza
	} else {
		this.price = 650;
	}
	
	this.OPizzaPrice = this.price;  // Assuming OPizzaPrice is a field in PizzaType

}


public void ExtraToppingsAdd() 
{
	
	//super.ExtraToppingsAdd();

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


public void ExtraCheeseAdd() 
{
	//super.ExtraCheeseAdd();
	
System.out.println("Extra cheese needed");
	
	  char ch= sc.next().charAt(0);
	
	//this.ExtraToppings=ExtraToppings;
	//System.out.println("Extracheese added");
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


public void Takeaway() {
	//this.price += TakeAwayPrice;
	//super.Takeaway();
	
	
	
	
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
	
		System.out.println("Delux Pizza:"+OPizzaPrice);
   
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
