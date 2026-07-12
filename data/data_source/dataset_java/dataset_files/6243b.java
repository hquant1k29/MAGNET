public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int longestNameInput = countries [0].length ();
			
        int longestPopInput = String.valueOf (populations [0]).length ();
			
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            int countLength = countries [i].length ();
				
            int popLength = String.valueOf (populations [i]).length ();
				
            longestNameInput = Math.max (longestNameInput, countLength);
				
            longestPopInput = Math.max (longestPopInput, popLength);
				
        
			}
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            System.out.printf("%-" + (longestNameInput+3) + "s | %" + (longestPopInput+1)+ "d\n", countries[i], populations[i]);
				
        
			}
    
		}

	}


}