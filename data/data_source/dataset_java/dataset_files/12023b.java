public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    for(int i = 0, len = countries.length;
		 i < len;
		 ++i)  {
		
        System.out.println(new StringBuilder().append(countries[i]).append(" : ").append(populations[i]));
			
    
		}

	}


}