public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	if (countries.length > 0)  {
		        // Finding the length of the longest input from both the input arrays
        int longestNameInput = 0;
			
        int longestPopInput = 0;
			
        for (int i = 0;
			 
        i < countries.length;
			 i++)  {
			
            longestNameInput = Math.max (longestNameInput, countries [i].length ());
				
            longestPopInput = Math.max (longestPopInput, String.valueOf (populations [i]).length ());
				
        
			}
        // Printing the input values in tabular format
        for (int i = 0;
			 
        i < countries.length;
			 i ++)  {
			
            System.out.print (String.format ("%-" + longestNameInput + "s", countries [i]));
				
            System.out.print (" | ");
				
            System.out.println (String.format ("%" + longestPopInput + "s", populations [i]));
				
        
			}
    
		}

	}


}