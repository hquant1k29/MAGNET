public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    char[] chars = s.toCharArray();
		
    List<Character> noDupes = new ArrayList<>();
		
 
    for(Character c : chars)  {
		
        if(!noDupes.contains(c))  {
			
            noDupes.add(c);
				
        
			}
    
		}
 
    String result = "";
		
 
    for(Character c : noDupes)  {
		
        result += c;
			
    
		}
 
    return result;
		

	}


}