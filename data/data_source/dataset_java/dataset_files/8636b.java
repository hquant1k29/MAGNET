public class GPTCloneBench  {

 public static String validName (Scanner input, Scanner histogram)  {
	
    String user = "";
		
    String name = input.next ();
		
    while (histogram.hasNextLine ())  {
		
        String line = histogram.nextLine ();
			
        if (name.equals (line))  {
			
            System.out.println ("This name exist");
				
            break;
				
        
			}
    
		}
    System.out.println ("Name not found");
		
    user = validName (input, histogram);
		
    return user;
		

	}


}