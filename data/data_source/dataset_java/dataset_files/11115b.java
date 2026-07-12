public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    Iterator<String> countryItr = Arrays.asList(countries).iterator();
		
    Iterator<Integer> popItr = Arrays.stream(populations).boxed().collect(Collectors.toList()).iterator();
		
    while (countryItr.hasNext() && popItr.hasNext())  {
		
        System.out.println(countryItr.next() + " : " + popItr.next());
			
    
		}

	}


}