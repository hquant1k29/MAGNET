public class GPTCloneBench  {

 public static void printTable(String[] countries, int[] populations)  {
	
    Iterator<String> ci = Arrays.stream(countries).iterator();
		
    IntStream.of(populations).forEach(p -> System.out.println(ci.next() + " : " + p));
		

	}


}