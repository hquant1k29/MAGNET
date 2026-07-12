public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	if (countries.length > 0)  {
		
        int longestNameInput = countries [0].length ();
			
        int longestPopInput = String.valueOf (populations [0]).length ();
			
        for (int i = 1;
			 
        i < countries.length;
			 i ++)  {
			
            longestNameInput = Math.max (longestNameInput, countries [i].length ());
				
            longestPopInput = Math.max (longestPopInput, String.valueOf (populations [i]).length ());
				
        
			}
        String format = String.format ("%%-%ds | %%%ds %%n", longestNameInput, longestPopInput);
			
        for (int i = 0;
			 
        i < countries.length;
			 i ++)  {
			
            System.out.printf (format, countries [i], populations [i]);
				
        
			}
    
		}

	}


}