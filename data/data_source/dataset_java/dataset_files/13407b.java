public class GPTCloneBench  {

 static String removeDuplicates(String s)  {
	
    List<Character> noDupes = new ArrayList<>();
		
    for (int i = 0;
		 i < s.length();
		 i++)  {
		
        Character c = s.charAt(i);
			
        if (!noDupes.contains(c))  {
			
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