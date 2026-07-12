public class GPTCloneBench  {

 public static void countString(String str, char searchKey)  {
	
    StringBuilder stringBuilder = new StringBuilder();
		
    for (char c : str.toCharArray())  {
		
        if (c == searchKey)  {
			
            stringBuilder.append(c).append("\n");
				
        
			}
    
		}
    System.out.println(stringBuilder.toString() + "Number of Occurrence of " + searchKey + " is " + stringBuilder.length() + " in string " + str);
		

	}


}