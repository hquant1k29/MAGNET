public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final Scanner input = new Scanner (System.in);
		
    String inString;
		
    do  {
		
        System.out.println ("Enter a binary number: ");
			
        inString = input.nextLine ();
			
        if (!inString.equals ("-1"))
            System.out.println (Integer.parseInt (inString, 2));
			
    
		} while (!inString.equals ("-1"));
		
    System.out.println ("All set !");
		

	}


}