public class GPTCloneBench  {

  public static void printTable (String [] countries, int [] populations)  {
	
    if (countries.length != 0)  {
		
        int maxNameLength = 0;
			
        int maxPopLength = 0;
			
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            int nameLength = countries[i].length();
				
            int populationLength = String.valueOf(populations[i]).length();
				
            maxNameLength = Math.max(maxNameLength, nameLength);
				
            maxPopLength = Math.max(maxPopLength, populationLength);
				
        
			}
        for (int i = 0;
			 i < countries.length;
			 i++)  {
			
            String output = String.format("%-" + (maxNameLength+3) + "s | %" + (maxPopLength + 1) + "d", countries[i], populations[i]);
				
            System.out.println(output);
				
        
			}
    
		}

	}


}