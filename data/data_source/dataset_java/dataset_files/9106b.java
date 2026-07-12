public class GPTCloneBench  {

public static void main (String [] args)  {
	
      Scanner input = new Scanner (System.in);
		
      int attempts = Integer.parseInt(input.nextLine().trim());
		
      for (int i = 0;
		 i < attempts;
		 i++)  {
		
          double probability = processTry (input);
			
          System.out.println (probability);
			
      
		}
      input.close ();
		

	}


}