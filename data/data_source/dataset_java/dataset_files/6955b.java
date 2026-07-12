public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner inputScan = new Scanner(System.in);
		
    int trials = inputScan.nextInt();
		
    for(int index = 0;
		 index < trials;
		 index++) {
		
        double probability = processTry(inputScan);
			
        System.out.println(probability);
			
    
		}
    inputScan.close();
		

	}

}