public class GPTCloneBench  {

public static void printTable(String [] countries, int [] pop)
 {
	
    java.util.stream.IntStream.range(0, countries.length).mapToObj(i ->
            String.format("%s | %d", countries[i], pop[i])).forEach(System.out::println);
		

	}


}