public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    IntStream.range(0, countries.length)
      .forEach(i -> System.out.println(countries[i] + " : " + populations[i]));
		

	}


}