public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
      BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		
      int replications = Integer.parseInt(bufferedReader.readLine().trim());
		
      for (int i = 0;
		 i < replications;
		 i++)  {
		
          double probability = processTry(bufferedReader);
			
          System.out.println(probability);
			
      
		}
      bufferedReader.close();
		

	}


}