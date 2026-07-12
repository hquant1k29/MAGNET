public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)
 {
	
    int size = countries.length;
		
    for(int i=0;
		 i<size;
		 i++)
     {
		
        System.out.println(String.format("%-15s | %s", countries[i], populations[i]));
			
    
		}

	}


}