public class GPTCloneBench  {

public static void main(String[] args)  {
	
    String str = "abcdabghplhhnfl".toLowerCase();
		
    SortedSet<Character> sortedSet = new TreeSet<>();
		    for (char c : str.toCharArray())  {
		
        sortedSet.add(c);
			
    
		}    for (char c : sortedSet)  {
		
        int count = str.length() - str.replaceAll(String.valueOf(c), "").length();
			
        if (count > 1)  {
			
            System.out.println("'" + c + "' comes " + count + " times.");
				
        
			}
    
		}

	}


}