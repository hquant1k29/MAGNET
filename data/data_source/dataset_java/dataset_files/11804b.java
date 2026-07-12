public class GPTCloneBench  {

 public static String myTrim (String input, String list)  {
	
    char[] cList = list.toCharArray();
		
    StringBuilder r = new StringBuilder(input);
		
    for(char c : cList)  {
		
        int index = r.indexOf(String.valueOf(c));
			
        while(index != -1)  {
			
            r.deleteCharAt(index);
				
            index = r.indexOf(String.valueOf(c));
				
        
			}
    
		}
    return r.toString();
		

	}


}