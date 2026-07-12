public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)
 {
	
    java.util.stream.IntStream.range(0, countries.length).forEach(i ->
     {
		
        System.out.printf("%s | %d\n", countries[i], populations[i]);
			
    
		});
		

	}


}