public class GPTCloneBench  {

public static void main (String [] args)  {
	
    final Scanner input = new Scanner (System.in);
		
    String inString;
		
    boolean loopTerminated = false;
		
    while (!loopTerminated)  {
		
        System.out.println ("Enter a binary number: ");
			
        inString = input.nextLine ();
			
        if (inString.equals ("-1")) loopTerminated = true;
			
        else System.out.println (Integer.parseInt (inString, 2));
			
    
		}
    System.out.println ("All set !");
		

	}


}