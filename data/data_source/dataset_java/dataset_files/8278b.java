public class GPTCloneBench  {

 public static void printTable (String [] countries, int [] populations)  {
	if (countries.length > 0)  {
		
        int longestNameInput = countries [0].length ();
			
        int longestPopInput = String.valueOf (populations [0]).length ();
			
        //finding the longest length of the elements presents in the given input
        for (int i = 0;
			
        i < countries.length;
			 i++)  {
			
            int countLength = countries[i].length();
				
            int popLength = String.valueOf(populations[i]).length();
				
            longestNameInput = (longestNameInput < countLength) ? countLength : longestNameInput;
				
            longestPopInput = (longestPopInput < popLength) ? popLength : longestPopInput;
				
        
			}
        //printing the elements in the tabular format
        for (int i = 0;
			
        i < countries.length;
			 i++)  {
			
            System.out.print(String.format("%-" + longestNameInput + "s", countries[i]));
				
            System.out.print(" | ");
				
            System.out.println(String.format("%" + longestPopInput + "s", populations[i]));
				
        
			}
    
		}

	}


}