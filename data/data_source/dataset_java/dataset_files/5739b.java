public class GPTCloneBench  {

private static char findFirstCharacter (String s)  {
	
    LinkedHashSet < Character > unique = new LinkedHashSet < > ();
		
    HashSet < Character > seen = new HashSet < > ();
		
    for (int i = 0;
		
    i < s.length ();
		 i ++)  {
		
        char c = s.charAt (i);
			
        if (seen.add (c)) unique.add (c);
			
        else unique.remove (c);
			
    
		}
    Iterator < Character > iterator = unique.iterator ();
		
    return  iterator.hasNext() ? iterator.next() : '_';
		

	}


}