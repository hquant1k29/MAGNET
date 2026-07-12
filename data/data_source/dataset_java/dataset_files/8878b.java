public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	if (countries.length > 0)  {
		
        int longestNameInput = countries [0].length ();
			
        int longestPopInput = String.valueOf (populations [0]).length ();
			
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
           int countLength = countries [i].length ();
				
            int popLength = String.valueOf (populations [i]).length ();
				
            if (countLength >= longestNameInput) longestNameInput = countLength;
				
            if (popLength >= longestPopInput) longestPopInput = popLength;
				
        
			}
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            System.out.print (String.format ("%-"+ longestNameInput +"s", countries [i]));
				
            System.out.print (" | ");
				            
            System.out.println (String.format ("%"+ longestPopInput +"s", populations [i]));
				            
        
			}
    
		}

	}


}