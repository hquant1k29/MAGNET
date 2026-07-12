public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    Map<String, Integer> countryPopMap = IntStream.range(0, countries.length).boxed()
                .collect(Collectors.toMap(i -> countries[i], i -> populations[i]));
		
    countryPopMap.forEach((country, population) -> System.out.println(String.format("%s | %s", country, population)));
		

	}


}