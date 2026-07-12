public class GPTCloneBench  {

    public static void main (String [] args)  {
	
        Scanner input = new Scanner (System.in);
		
        long inString;
		
        while (true)  {
		
            System.out.println ("Enter a binary number: ");
			
            inString = Long.parseLong (input.nextLine (), 2);
			
            if (inString == -1) break;
			
            System.out.println (Long.toBinaryString (inString));
			
        
		}
        System.out.println ("All set !");
		

	}


}