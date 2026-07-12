public class GPTCloneBench  {

 public static void countString (String str, char searchKey)  {
	
    int count = 0;
		
    for(char ch : str.toCharArray()) {
		
        if(ch == searchKey)  {
			
            count++;
				
        
			}
    
		}
    System.out.println("Number of Occurrence of " + searchKey + 
                        " is " + count + " in string " + str);
		 

	}


}