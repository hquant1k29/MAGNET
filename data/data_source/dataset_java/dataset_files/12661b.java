public class GPTCloneBench  {

public boolean isAnagram(String s1, String s2)  {
	
    List<String> s1List = new ArrayList<>(Arrays.asList(s1.split("")));
		
    List<String> s2List = new ArrayList<>(Arrays.asList(s2.split("")));
		
    Collections.sort(s1List);
		
    Collections.sort(s2List);
		
    return s1List.equals(s2List);
		

	}


}