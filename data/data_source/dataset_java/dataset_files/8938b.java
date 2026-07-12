public class GPTCloneBench  {

public static void main (String [] args)  {
	
      BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		
      int tries = Integer.parseInt(reader.readLine().trim());
		
      for (int i = 0;
		 i < tries;
		 i++)  {
		
          double probability = processTry(reader);
			
          System.out.println(probability);
			
      
		}
      reader.close();
		

	}

}