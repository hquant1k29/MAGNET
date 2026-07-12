public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	if (countries.length > 0)  {
		
        int longestNameInput = 0;
			
        int longestPopInput = 0;
			
        //finding the length of the longest elements present in the input arrays
        for (int i = 0;
			 
        i < countries.length;
			 i ++)  {
			
            longestNameInput = Math.max (longestNameInput, countries [i].length ());
				
            longestPopInput = Math.max (longestPopInput, String.valueOf (populations [i]).length ());
				
        
			}
        String paddedFormatString = String.format ("%%-%ds | %%%ds %%n", longestNameInput, longestPopInput);
			
        for (int i = 0;
			 
        i < countries.length;
			 i ++)  {
			
            System.out.printf (paddedFormatString, countries [i], populations [i]);
				
        
			}
    
		}

	}


}