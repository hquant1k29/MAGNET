public class GPTCloneBench  {

 public static void printTable(String[] countries, int[] populations)  {
	
    List<String> countryList = Arrays.asList(countries);
		
    List<Integer> populationList = Arrays.stream(populations).boxed().collect(Collectors.toList());
		
    IntStream.range(0, countryList.size()).forEach(i -> System.out.println(countryList.get(i) + ":" + populationList.get(i)));
		

	}


}