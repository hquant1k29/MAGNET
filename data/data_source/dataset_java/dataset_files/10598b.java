public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	 if (countries.length > 0)  {
		
        List<String> populationString = new ArrayList<>();
			
        int longestNameInput = countries [0].length ();
			
        int longestPopInput = String.valueOf (populations [0]).length ();
			
        for (int i = 0;
			 i < populations.length;
			 i++) {
			
            populationString.add(String.valueOf(populations[i]));
				
        
			}        for(int i = 1;
			 i < countries.length;
			 i++) {
			
            int nameLength = countries[i].length();
				
            int popLength = populationString.get(i).length();
				            if(nameLength > longestNameInput) {
				
                longestNameInput = nameLength;
					
            
				}
            if(popLength > longestPopInput) {
				
                longestPopInput = popLength;
					
            
				}
        
			}        for (int i = 0;
			 i < countries.length;
			 i++) {
			
            String wordLeftPadded = String.format("%1$-" + longestNameInput + "s", countries[i]);
				
            String popLeftPadded = String.format("%1$-" + longestPopInput + "s", populationString.get(i));
				
            System.out.println(wordLeftPadded + " | " + popLeftPadded);
				
        
			}
    
		}

	}


}