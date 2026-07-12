public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int longestNameLength = Integer.MIN_VALUE;
			
        int longestPopLength = Integer.MIN_VALUE;
			
        for (int i = 0 ;
			 i < countries.length ;
			 i++) {
			
            int nameLength = countries[i].length();
				
            int populationLength = String.valueOf(populations[i]).length();
				
            longestNameLength = Math.max(longestNameLength, nameLength);
				
            longestPopLength = Math.max(longestPopLength, populationLength);
				
        
			}
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            System.out.printf("%-" + (longestNameLength+3) + "s | %" + (longestPopLength + 1) + "d \n", countries[i], populations[i]);
				
        
			}
    
		}

	}


}