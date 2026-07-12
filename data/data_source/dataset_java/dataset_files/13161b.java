public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    List<String> countryList = Arrays.asList(countries);
		
    List<Integer> popList = Arrays.stream(populations).boxed().collect(Collectors.toList());
		
    IntStream.range(0, countryList.size())
      .forEach(i -> System.out.println(countryList.get(i) + " : " + popList.get(i)));
		

	}


}