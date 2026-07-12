public class GPTCloneBench  {

public static void printTable(String[] countries, int[] populations)
 {
	
    for(int i=0;
		i<countries.length;
		i++)
     {
		
        System.out.println(countries[i] + " | " + new java.text.DecimalFormat("#").format(populations[i]));
			
    
		}

	}


}