public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    double length = 0.39370;
		
    System.out.println ("Welcome to simple convertor.");
		
    boolean cont = true;
		
    while (cont)  {
		
        System.out.println ("Pick an option and its corresponding letter to select.");
			
        System.out.println ("Gallons to Liters: g");
			
        System.out.println ("Liters to Gallons: l");
			
        System.out.println ("Inches to Centimeters: i");
			
        System.out.println ("Centimeters to Inches: ce");
			
        System.out.println ("");
			
        System.out.println ("Make your choice: ");
			
        String choice = input.nextLine ();
			
        if (choice.equals ("g"))  {
			
            float gallons;
				
            System.out.println ("Enter volume in Gallons: ");
				
            gallons = input.nextInt ();
				
            gallons = (gallons * 3.78541);
				
            System.out.println ("Volume in Liters = " + gallons);
				
        
			} else if (choice.equals ("l"))  {
			
            float liters;
				
            System.out.println ("Enter volume in Liters: ");
				
            liters = input.nextInt ();
				
            liters = (liters / 3.78541);
				
            System.out.println ("Volume in Gallons = " + liters);
				
        
			} else if (choice.equals ("i"))  {
			
            double inches;
				
            System.out.println ("Enter length in Inches: ");
				
            inches = input.nextInt ();
				
            inches = (inches / length);
				
            System.out.println ("Length in Centimeters = " + inches);
				
        
			} else if (choice.equals ("ce"))  {
			
            double centimeters;
				
            System.out.println ("Enter length in Centimeters: ");
				
            centimeters = input.nextInt ();
				
            centimeters = (centimeters * length);
				
            System.out.println ("Length in Inches is = " + length);
				
        
			}
        choice = input.nextLine ();
			
        if ("redo".equals (choice))  {
			
            cont = true;
				
        
			} else  {
			
            cont = false;
				
        
			}
    
		}

	}


}