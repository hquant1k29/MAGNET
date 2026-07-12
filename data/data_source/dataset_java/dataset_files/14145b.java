public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader inputData = new BufferedReader(new InputStreamReader(System.in));
		
    int roundNr = Integer.parseInt(inputData.readLine().trim());
		
    for (int i = 0;
		 i < roundNr;
		 i++)  {
		
        double probability = processTry(inputData);
			
        System.out.println(probability);
			
    
		}
    inputData.close();
		

	}


}