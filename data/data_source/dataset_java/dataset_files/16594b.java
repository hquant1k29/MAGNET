public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)
 {
	
    for(int i=0;
		 i<countries.length;
		 i++)
     {
		
        System.out.printf("%-10s | %d\n", countries[i], populations[i]);
			
    
		}

	}


}