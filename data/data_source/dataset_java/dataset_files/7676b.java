public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int longestNameInput = 0;
			
        int longestPopInput = 0;
			
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            int countLength = countries [i].length ();
				
            int popLength = String.valueOf (populations [i]).length ();
				
            if (countLength > longestNameInput) longestNameInput = countLength;
				
            if (popLength > longestPopInput) longestPopInput = popLength;
				
        
			}
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            System.out.printf("%-" + (longestNameInput+3) + "s | %" + (longestPopInput+1) + "d\n", countries[i], populations[i]);
				
        
			}
    
		}

	}


}