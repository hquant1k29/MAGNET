public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    AtomicInteger i = new AtomicInteger();
		
    Arrays.stream(countries)
      .forEach(country -> System.out.println(country + " : " + populations[i.getAndIncrement()]));
		

	}


}