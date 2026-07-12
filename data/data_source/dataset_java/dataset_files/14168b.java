public class GPTCloneBench  {

 public static void printTable(String[] countries, int[] populations)  {
	 
    int longestCountryName = 0;
		 
    int maxPopulationLength = 0;
		 
 
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		 
        if (longestCountryName < countries[i].length())  {
			 
            longestCountryName = countries[i].length();
				 
        
			} 
        int population = populations[i];
			 
        int populationLength = 0;
			 
        while (population > 0)  {
			 
            population = population / 10;
				 
            populationLength++;
				 
        
			} 
        if (populationLength > maxPopulationLength)  {
			 
            maxPopulationLength = populationLength;
				 
        
			} 
    
		} 
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		 
        System.out.format("%-" + longestCountryName + "s | %" + maxPopulationLength + "d\n", countries[i], populations[i]);
			 
    
		} 

	}


}