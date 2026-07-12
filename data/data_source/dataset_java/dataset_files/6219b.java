public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    int maxLength = 10;
		
    int maxLengthCountry = countries.length > 0 ? java.util.Arrays.stream(countries).mapToInt(String::length).max().getAsInt() : maxLength;
		
    int maxLengthPopulation = populations.length > 0 ? java.util.Arrays.stream(populations).mapToObj(Integer::toString).mapToInt(String::length).max().getAsInt() : maxLength;
		
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		
        System.out.printf("%-" + maxLengthCountry + "s | %" + maxLengthPopulation + "d\n", countries[i], populations[i]);
			
    
		}

	}

}