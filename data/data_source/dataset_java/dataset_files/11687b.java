public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    int occurrences = 0;
		
    for(int i=0;
		 i< str.length();
		 i++)  {
		
        if(str.charAt(i) == searchKey)  {
			
            occurrences++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}