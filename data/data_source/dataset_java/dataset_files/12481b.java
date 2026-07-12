public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int maxNameInput = 0;
			
        int maxPopInput = 0;
			
        for(int i = 0;
			 i < countries.length;
			 i++)  {
			
            int countLength = countries[i].length();
				
            int popLength = String.valueOf(populations[i]).length();
				
            if(countLength > maxNameInput)  {
				
                maxNameInput = countLength;
					
            
				}
            if(popLength > maxPopInput)  {
				
                maxPopInput = popLength;
					
            
				}
        
			}
        for(int i = 0;
			 i < countries.length;
			 i++)  {
			
            System.out.printf("%- " + (maxNameInput+3) + "s|%" + (maxPopInput+1) + "d\n", countries[i], populations[i]);
				
        
			}
    
		}

	}


}