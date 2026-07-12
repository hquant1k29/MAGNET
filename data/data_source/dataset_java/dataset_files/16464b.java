public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations) 
 {
	
    java.util.stream.Stream.iterate(0, i -> i + 1).limit(countries.length).forEach(i ->  {
		
        System.out.println(countries[i] + " | " + populations[i]);
			
    
		});
		

	}


}