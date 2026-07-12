public class GPTCloneBench  {

 public static void countString(String str, char searchKey) {
	
   int count = 0;
		
   int index = 0;
		
   while (index >= 0 ) {
		
      index = str.indexOf(searchKey, index);
			
      if (index >= 0) {
			
        count++;
				
        index++;
				
      
			}
   
		}
   System.out.println("Number of Occurrence of " + searchKey + " is " + count + " in string " + str);
		

	}


}