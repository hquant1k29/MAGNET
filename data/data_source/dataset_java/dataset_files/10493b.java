public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    int occurrences = 0;
		
    Iterator<Character> it = str.chars().iterator();
		
    while(it.hasNext())  {
		
        if(it.next() == searchKey)  {
			
            occurrences++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + searchKey + " is " + occurrences + " in string " + str);
		

	}


}