public class GPTCloneBench  {

 public static void countString(String str, char searchKey) 
 {
	 
    int counter = 0;
		 
    int index = str.indexOf(searchKey);
		 
    while (index != -1) 
     {
		 
        counter++;
			 
        index = str.indexOf(searchKey, index + 1);
			 
    
		} 
    System.out.println("Number of Occurrence of " + searchKey + 
                       " is " + counter + " in string " + str);
		 

	} 


}