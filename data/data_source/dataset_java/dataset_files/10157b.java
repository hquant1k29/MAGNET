public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    Map<String, Integer> map = new LinkedHashMap<>();
		
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		
        map.put(countries[i], populations[i]);
			
    
		}
    map.forEach((k, v) -> System.out.println(k + " : " + v));
		

	}


}