public class GPTCloneBench  {

public static void printTable (String [] countries, int [] populations)  {
	
    int length = countries.length;
		
    for(int i = 0;
		 i < length;
		 i++) {
		
        System.out.printf("%s | %s\n", countries[i], populations[i]);
			
    
		}

	}


}