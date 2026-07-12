public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    int defaultLength = 10;
		
    int maxCountryLength = stream (countries).mapToInt (String::length).max().orElse(defaultLength);
		
    int maxPopulationLength = stream (populations).mapToObj (Integer::toString).mapToInt(String::length).max().orElse(defaultLength);
		
    for (String country : countries)  {
		
        for (int population : populations)  {
			
            System.out.format("%-" + maxCountryLength + "s | %" + maxPopulationLength + "d\n", country, population);
				
	
			}
   
		}

	}


}