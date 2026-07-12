public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    if (countries.length != 0)  {
		
        int longestNameInput = getLongestNameLength(countries);
			
        int longestPopInput = getLongestPopLength(populations);
			
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            System.out.print(countries[i]);
				
            for (int j = 0;
				 j < (longestNameInput - countries[i].length());
				 j++)  {
				
                System.out.print(" ");
					
            
				}
            System.out.print(" | ");
				
            for (int k = 0;
				 k < (longestPopInput - String.valueOf(populations[i]).length());
				 k++)  {
				
                System.out.print(" ");
					
            
				}
            System.out.println(populations[i]);
				
        
			}
    
		}

	}


}