public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    if(countries != null && populations != null)  {
		
        for(int i = 0;
			 i < countries.length;
			 i++) {
			
            System.out.println(countries[i] + " | " + populations[i]);
				
        
			}
    
		}

	}


}