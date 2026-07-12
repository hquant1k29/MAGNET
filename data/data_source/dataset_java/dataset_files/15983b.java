public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    int[] counters = new int[128];
		
    for (char c : str.toCharArray())  {
		
        counters[c]++;
			
    
		}
    for (int i = 0;
		 i < counters.length;
		 i++)  {
		
        if (counters[i] > 1)  {
			
            System.out.println("'" + (char) i + "' comes " + counters[i] + " times.");
				
        
			}
    
		}

	}


}