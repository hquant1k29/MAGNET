public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)
 {
	
    java.util.Arrays.stream(countries).forEach(country ->  {
		
        int i = java.util.Arrays.asList(countries).indexOf(country);
			
        System.out.printf("%s | %d\n", country, populations[i]);
			
    
		});
		

	}


}