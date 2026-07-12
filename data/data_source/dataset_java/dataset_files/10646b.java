public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    int maxLength = Math.max(countries.length, populations.length);
		
    for (int i = 0;
		 i < maxLength;
		 i++)  {
		
        System.out.println(countries[i] + " : " + populations[i]);
			
    
		}

	}


}