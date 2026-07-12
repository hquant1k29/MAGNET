public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int longestNameInput = 0;
			
        int longestPopInput = 0;
			
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            int countLength = countries[i].length();
				
            int popLength = Integer.toString(populations[i]).length();
				
            if (countLength > longestNameInput) longestNameInput = countLength;
				
            if (popLength > longestPopInput) longestPopInput = popLength;
				
        
			}
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            String output = String.format("%-" + longestNameInput + "s | %" + longestPopInput + "d", countries[i], populations[i]);
				
            System.out.println(output);
				
        
			}
    
		}

	}


}