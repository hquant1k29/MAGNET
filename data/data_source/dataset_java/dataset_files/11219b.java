public class GPTCloneBench  {

static boolean isAnagram(String s1, String s2)  {
	  
    List<Character> list1 = s1.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
		  
    List<Character> list2 = s2.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
		  
    Collections.sort(list1);
		  
    Collections.sort(list2);
		  
    return list1.equals(list2);
		  

	}


}