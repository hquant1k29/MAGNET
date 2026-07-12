public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    int maxCountryLength = Arrays.stream(countries).mapToInt(String::length).max().orElse(0);
		
    int maxPopulationLength = Arrays.stream(populations).mapToObj(String::valueOf).mapToInt(String::length).max().orElse(0);
		
    IntStream.range(0, countries.length)
        .forEach(i -> System.out.printf("%-" + maxCountryLength + "s | %-" + maxPopulationLength + "d%n", countries[i], populations[i]));
		

	}


}