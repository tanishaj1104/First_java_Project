import java.util.*;
public class Bill {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	
		// TODO Auto-generated method stub
		System.out.println("--------Welcome to PizzaMania shop-------");
		System.out.println("which pizza");
		Scanner sc=new Scanner(System.in);
		System.out.println("1.veg 2.Noveg 3.Delux veg 4.Delux nonveg");
		int ch=sc.nextInt();
		//Boolean Delux_veg;
		switch(ch)
		{
		
		case 1:
 		   
		Pizza_type v=new Pizza_type(true);
		v.ExtraToppingsAdd();
		v.ExtraCheeseAdd();
		v.Takeaway();
		v.generateBill();
		break;
		
		case 2:
			Pizza_type n=new Pizza_type(false);
			n.ExtraToppingsAdd();
			n.ExtraCheeseAdd();
			n.Takeaway();
			n.generateBill();
			break;
			
		case 3:	
		
		Delux_type dv=new Delux_type(true);
		dv.ExtraToppingsAdd();
		dv.ExtraCheeseAdd();
		dv.Takeaway();
		dv.generateBill();
		break;
		
		case 4:
			Delux_type dn=new Delux_type(false);
			dn.ExtraToppingsAdd();
			dn.ExtraCheeseAdd();
			dn.Takeaway();
			dn.generateBill();
			break;
			
		
		
		
		}
	}

}
