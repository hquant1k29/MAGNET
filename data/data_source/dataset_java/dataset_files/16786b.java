public class GPTCloneBench  {

 public static void countString (String str, char searchKey) {
	 
    int count = 0;
		 
    char[] charArray = str.toCharArray();
		 
    for (int i = 0;
		 i < charArray.length;
		 i++) {
		 
            if (charArray[i] == searchKey)  {
			 
                count++;
				 
             
			} 
        
		} 
    System.out.println("Number of Occurrence of " + searchKey + 
                       " is " + count + " in string " + str);
		 

	} 


}