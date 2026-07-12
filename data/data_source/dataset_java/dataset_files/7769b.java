public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    int maxLength = 10;
		
    int maxLengthCountry = java.util.Arrays.stream(countries).mapToInt(String::length).max().orElse(maxLength);
		
    int maxLengthPopulation = Integer.toString(java.util.Arrays.stream(populations).max().getAsInt()).length();
		
    maxLengthPopulation = maxLengthPopulation > maxLength ? maxLengthPopulation : maxLength;
		
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		
        System.out.printf("%-" + maxLengthCountry + "s | %" + maxLengthPopulation + "d\n", countries[i], populations[i]);
			
    
		}

	}


}