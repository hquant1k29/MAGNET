public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    if(countries == null || populations == null) return;
		
    IntStream.range(0, countries.length).forEach(index -> System.out.println(countries[index] + "|" + populations[index]));
		

	}


}