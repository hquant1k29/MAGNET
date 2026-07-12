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
				
        if (nameLength > maxNameLength) maxNameLength = nameLength;
				
        if (populationLength > maxPopLength) maxPopLength = populationLength;
				
    
			}
    for (int i = 0;
			 i < countries.length;
			 i++)  {
			
        String tempPreString = String.format("%-" + (maxNameLength+3) + "s | ", countries[i]);
				
        String tempPostString = String.format("%" + (maxPopLength + 1) + "d \n", populations[i]);
				
        System.out.print(tempPreString);
				
        System.out.print(tempPostString);
				
    
			}
    
		}

	}


}