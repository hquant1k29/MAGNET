public class GPTCloneBench  {

private static String decrypt(final String s)  {
	
    final List<Integer>crypt = new ArrayList<>();
		
    final String[] groups = s.split("#");
		
    for (int i = 0;
		 i < groups.length;
		 i++)  {
		
        final String group = groups[i];
			
        for (int j = 0;
			 j < group.length();
			 j++)
            crypt.add(Integer.valueOf(group.substring(j, j + 1)));
			
        if (i == (groups.length - 1) && !s.endsWith("#"))  {
			
            int k = group.length();
				
            while (k > 2)  {
				
                k -= 1;
					
                crypt.add(Integer.valueOf(group.substring(k, k + 1)));
					
            
				}
        
			}
    
		}
    final StringBuilder n = new StringBuilder(crypt.size());
		
    for (final Integer c : crypt)  {
		
        final char d = (char) (('a' + c) - 1);
			
        n.append(d);
			
    
		}
    return n.toString();
		

	}


}