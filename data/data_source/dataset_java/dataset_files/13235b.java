public class GPTCloneBench  {

 
public boolean isAnagram (String s1, String s2)  {
	
    if (s1.length() != s2.length())  {
		
        return false;
			
    
		}
    List<Character> s1List = s1.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
		
    List<Character> s2List = s2.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
		
    Collections.sort(s1List);
		
    Collections.sort(s2List);
		
    return s1List.equals(s2List);
		

	}


}