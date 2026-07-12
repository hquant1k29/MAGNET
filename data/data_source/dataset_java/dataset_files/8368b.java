public class GPTCloneBench  {

public static void main (String [] args)  {
	
   Scanner inputScanner = new Scanner (System.in);
		
   String binaryInput;
		
   do  {
		
       System.out.println ("Enter a binary number: ");
			
       binaryInput = inputScanner.nextLine ();
			
       System.out.println (Integer.parseInt (binaryInput, 2));
			
   
		} while (!binaryInput.equals ("-1"));
		
   System.out.println ("All set !");
		

	}


}