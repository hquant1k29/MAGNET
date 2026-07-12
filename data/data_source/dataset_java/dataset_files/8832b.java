public class GPTCloneBench  {

public static void main (String [] args)  {
	
      Scanner sc = new Scanner (System.in);
		
      int iterations = sc.nextInt();
		
      for (int i = 0;
		 i < iterations;
		 i++)  {
		
          double probability = processTry (sc);
			
          System.out.println (probability);
			
      
		}
      sc.close ();
		

	}

}