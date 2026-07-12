public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    java.util.List<String> countryList = java.util.Arrays.asList(countries);
		
    int maxLength = 10;
		
    int maxLengthCountry = countryList.stream().mapToInt(String::length).max().orElse(maxLength);
		
    int maxLengthPopulation = countryList.stream().map(c -> populations[countryList.indexOf(c)]).mapToInt(Integer::toString).map(String::length).max().orElse(maxLength);
		
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		
        System.out.printf("%-" + maxLengthCountry + "s | %" + maxLengthPopulation + "d\n", countries[i], populations[i]);
			
    
		}

	}


}