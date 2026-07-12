public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)  {
	
    for (int i = 0;
		 i < countries.length;
		 i++)  {
		
        System.out.println(String.format("%s (%s)", countries[i], populations[i]));
			
    
		}

	}


}