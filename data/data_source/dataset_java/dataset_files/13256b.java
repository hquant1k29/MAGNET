public class GPTCloneBench  {

 public static boolean contains (String a, String b)  {
	
    Set<Character> setA = new TreeSet<>();
		
    Set<Character> setB = new TreeSet<>();
		
    
    for(int i=0;
		 i<a.length();
		 i++) {
		
        setA.add(a.charAt(i));
			
    
		}    for(int i=0;
		 i<b.length();
		 i++) {
		
        setB.add(b.charAt(i));
			
    
		}    boolean status = true;
		
    for(char c : setA)  {
		
        if (!setB.contains(c))
            status = false;
			
    
		}
    return status;
		

	}


}