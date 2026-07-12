public class GPTCloneBench  {

public static void main (String [] args)  {
	
      Scanner scanObj = new Scanner(System.in);
		
      int reps = scanObj.nextInt();
		
      for(int i = 0;
		 i < reps;
		 i++)  {
		
        double prob = processTry(scanObj);
			
        System.out.println(prob);
			
      
		}
      scanObj.close();
		                                                  

	}

}