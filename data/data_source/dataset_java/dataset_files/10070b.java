public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	 if (countries.length > 0)  {
		        // Finding the length of longest input from the given arrays
        int maxStringLength = Integer.MIN_VALUE;
			
        for (String country : countries)  {
			
            maxStringLength = Math.max (maxStringLength, country.length ());
				
        
			}
        for (int population : populations)  {
			
            maxStringLength = Math.max (maxStringLength, String.valueOf (population).length ());
				
        
			}
        // Appending a space character to the end of the input to create a tabular format
        for (int i = 0;
			
        i < countries.length;
			 i ++)  {
			
            System.out.print (String.format ("%-" + (maxStringLength + 1) + "s", countries [i]));
				
            System.out.print ("|");
				
            System.out.println (String.format ("%" + (maxStringLength + 1) + "s", populations [i]));
				
        
			}
    
		}

	}


}