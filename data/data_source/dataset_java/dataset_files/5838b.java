public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    int defaultLength = 10;
		
    int maxCountryLength = stream (countries).mapToInt (String :: length).max ().orElse (defaultLength);
		
    int maxPopulationLength = stream (populations).mapToObj (Integer :: toString).mapToInt (String :: length).max ().orElse (defaultLength);
		
    for (int i = 0;
		
    i < countries.length;
		 i ++)  {
		
        System.out.format (String.format ("%%-%ds | %%%dd\n", maxCountryLength, maxPopulationLength), countries [i], populations [i]);
			
        System.out.println (String.format ("%-" + maxCountryLength + "s | %" + maxPopulationLength + "d", countries [i], populations [i]));
			
    
		}

	}


}