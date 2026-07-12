public class GPTCloneBench  {

 private static String decrypt(final String s)  {
	
    List < Integer > crypt = new ArrayList < > ();
		
    String[] groups = s.split("#");
		
    for (int i = 0;
		 i < groups.length;
		 i++)  {
		
        String group = groups[i];
			
        int j = 0;
			
        if (i == (groups.length - 1) && !s.endsWith("#"))  {
			
            j = group.length() - 1;
				
        
			} else if (group.length() > 2)  {
			
            j = group.length() - 2;
				
        
			}
        for (int k = 0;
			 k < j;
			 k++)  {
			
            crypt.add(Integer.valueOf(group.substring(k, k + 1)));
				
        
			}
        if (j < group.length())  {
			
            crypt.add(Integer.valueOf(group.substring(j, group.length())));
				
        
			}
    
		}
    StringBuilder n = new StringBuilder(crypt.size());
		
    for (Integer c : crypt)  {
		
        char d = (char)(('a' + c) - 1);
			
        n.append(d);
			
    
		}
    return n.toString();
		

	}


}