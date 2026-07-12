public class GPTCloneBench  {

    public static void main (String [] args)  {
	
        Scanner input = new Scanner (System.in);
		
        long num;
		
        while (true)  {
		
            System.out.println ("Enter a binary number: ");
			
            num = input.nextLong ();
			
            if (num == -1) break;
			
            System.out.println (Long.toBinaryString (num));
			
        
		}
        System.out.println ("All set !");
		

	}


}