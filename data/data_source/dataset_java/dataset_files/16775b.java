public class GPTCloneBench  {

 public static void countString(String str, char searchKey) {
	 
    int count = 0;
		 
    int len = str.length();
		 
    for(int pos = 0;
		 pos<len ;
		 pos++) {
		 
        if(str.charAt(pos) == searchKey) {
			 
            count++;
				  
        
			} 
    
		} 
    System.out.println(" Number of Occurrence of " + searchKey + 
                       " is " + count + " in string " + str);
		 

	} 


}