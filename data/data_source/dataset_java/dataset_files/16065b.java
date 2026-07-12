public class GPTCloneBench  {

public static void printTable(String [] countries, int[] populations)
 {
	
    StringBuilder str = new StringBuilder();
		
    for(int i=0;
		 i< countries.length;
		 i++)
     {
		
        str.append(String.format("%-10s %s", countries[i], populations[i]));
			
        str.append("\n");
			
    
		}
    System.out.println(str);
		

	}


}