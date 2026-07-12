public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner input = new Scanner (System.in);
		
    double length = 0.39370;
		
    System.out.println ("Welcome to simple convertor.");
		
    boolean cont = true;
		
    while (cont)  {
		
        System.out.println ("Pick an option and its corresponding letter to select.");
			
        System.out.println ("Kilometers to Miles: k");
			
        System.out.println ("Miles to Kilometers: m");
			
        System.out.println ("Inches to Centimeters: i");
			
        System.out.println ("Centimeters to Inches: ce");
			
        System.out.println ("");
			
        System.out.println ("Make your choice: ");
			
        String choice = input.nextLine ();
			
        if (choice.equals ("k"))  {
			
            float kilometers;
				
            System.out.println ("Enter distance in Kilometers: ");
				
            kilometers = input.nextInt ();
				
            kilometers = (kilometers * 0.62137);
				
            System.out.println ("Distance in Miles = " + kilometers);
				
        
			} else if (choice.equals ("m"))  {
			
            float miles;
				
            System.out.println ("Enter distance in Miles: ");
				
            miles = input.nextInt ();
				
            miles = (miles / 0.62137);
				
            System.out.println ("Distance in Kilometers = " + miles);
				
        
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