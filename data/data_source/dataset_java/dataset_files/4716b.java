public class GPTCloneBench  {

    public static void main (String [] args)  {
	
        Scanner input = new Scanner (System.in);
		
        String inString;
		
        while (true)  {
		
            System.out.println ("Enter a binary number: ");
			
            inString = input.nextLine ();
			
            if (inString.equals ("-1")) break;
			
            System.out.println (Integer.toBinaryString (Integer.parseInt (inString)));
			
        
		}
        System.out.println ("All set !");
		

	}


}