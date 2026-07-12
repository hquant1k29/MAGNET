public class GPTCloneBench  {

 public static void countString (String str, char searchKey) {
	 
     int count = 0;
		 
     char[] strArray = str.toCharArray();
		 
     
     for (int i = 0;
		 i < strArray.length;
		 i++)  {
		 
            if (strArray[i] == searchKey)  {
			 
                count++;
				 
             
			} 
        
		} 
     System.out.println("Number of Occurrence of " + searchKey + 
                        " is " + count + " in string " + str);
		 

	}


}