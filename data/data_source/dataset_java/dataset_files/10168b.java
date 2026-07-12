public class GPTCloneBench  {

public static void main (String [] args) throws IOException  {
	
    BufferedReader readData = new BufferedReader(new InputStreamReader(System.in));
		
    int trialNum = Integer.parseInt(readData.readLine().trim());
		
    for (int i = 0;
		 i < trialNum;
		 i++)  {
		
        double probability = processTry(readData);
			
        System.out.println(probability);
			
    
		}
    readData.close();
		

	}


}