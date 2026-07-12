public class GPTCloneBench  {

 public static void printTable(String[] countries, int[] populations)  {
	
    Arrays.stream(countries).forEach(c -> System.out.println(c + " : " + populations[Arrays.asList(countries).indexOf(c)]));
		

	}


}