public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    IntStream.range(0, countries.length).mapToObj(i -> countries[i] + " | " + populations[i]).forEach(System.out::println);
		

	}


}