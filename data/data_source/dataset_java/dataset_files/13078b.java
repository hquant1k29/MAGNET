public class GPTCloneBench  {

 public static boolean contains (String a, String b)  {
	
    List<Character> listA = new ArrayList<Character>();
		
    List<Character> listB = new ArrayList<Character>();
			for (char c : a.toCharArray())  {
		
	  if (!listA.contains(c))
	    listA.add(c);
			
	
		}	for (char c : b.toCharArray())  {
		
	  if (!listB.contains(c))
	    listB.add(c);
			
	
		}	boolean status = true;
		
	for (Character c : listA)  {
		
	  if (!listB.contains(c))
	    status = false;
			
	
		}
	return status;
		

	}


}