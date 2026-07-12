public class GPTCloneBench  {

 public static String joinArrayList (String separator, String...values)  {
	
    if (values.length == 0) return "";
		 
    LinkedList<Character> joinedList = new LinkedList<>();
		
    int totalSize = (values.length - 1) * separator.length();
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        if (values[i] == null) values[i] = "";
			
        else totalSize += values[i].length();
			
    
		}
    int count = 0;
		
    for (int i = 0;
		 i < values.length;
		 i++)  {
		
        for (int k = 0;
			 k < values[i].length();
			 k++)  {
			
            joinedList.add(values[i].charAt(k));
				
            count++;
				
        
			}
        if (i != values.length -1)  {
			
            for (int l = 0;
				 l < separator.length();
				 l++)  {
				
                joinedList.add(separator.charAt(l));
					
                count++;
					
            
				}
        
			}
    
		}
    char[] joinedArr = new char[count];
		
    for (int p = 0;
		 p < joinedList.size();
		 p++) {
		
        joinedArr[p] = joinedList.get(p);
			
    
		}
    return new String(joinedArr);
		

	}


}