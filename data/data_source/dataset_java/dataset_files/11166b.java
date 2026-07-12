public class GPTCloneBench  {

 public static void countString (String str, char searchKey) {
	 
    String temp = str;
		 
    int count = 0;
		 
    for(int i=0;
		 i<temp.length();
		 i++) {
		 
        if(temp.charAt(i)==searchKey) {
			 
            count++;
				 
            temp = temp.substring(i + 1);
				 
        
			} 
    
		} 
    System.out.println(" Number of Occurrence of " + searchKey + 
                       " is " + count + " in string " + str);
		 

	} 


}