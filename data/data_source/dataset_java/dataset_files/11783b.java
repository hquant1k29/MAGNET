public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
		
    int trials = Integer.parseInt(bufferedReader.readLine().trim());
		
    for (int i = 0;
		 i < trials;
		 i++)  {
		
        double probability = processTry(bufferedReader);
			
        System.out.println(probability);
			
    
		}
    bufferedReader.close();
		

	}


}