public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	    // Find the longest name and population inputs
    int longestNameInput = 0;
		
    int longestPopInput = 0;
		
    if (countries.length != 0)  {
		
        longestNameInput = countries[0].length();
			
        longestPopInput = String.valueOf(populations[0]).length();
			
        for (String country : countries)  {
			
            longestNameInput = Math.max(longestNameInput, country.length());
				
        
			}
        for (int population : populations)  {
			
            longestPopInput = Math.max(longestPopInput, String.valueOf(population).length());
				
        
			}
    
		}    // Print the table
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