public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    List<String> countryList = Arrays.asList(countries);
		
    List<Integer> populationsList = IntStream.of(populations).boxed().collect(Collectors.toList());
		
    countryList.forEach(country -> System.out.println(country + " | " + populationsList.get(countryList.indexOf(country))));
		

	}


}