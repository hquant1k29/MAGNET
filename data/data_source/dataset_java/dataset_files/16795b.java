public class GPTCloneBench  {

 private static String decrypt(final String s)  {
	
    List<Integer> crypt = new ArrayList<>();
		
    String[] groups = s.split("#");
		
    for (int i = 0;
		 i < groups.length;
		 i++)  {
		
        String group = groups[i];
			
        int maximumLength = group.length();
			
        if (i == groups.length - 1 && !s.endsWith("#"))  {
			
            maximumLength = group.length() - 1;
				
        
			} else if (group.length() > 2)  {
			
            maximumLength = group.length() - 2;
				
        
			}
        for (int j = 0;
			 j < maximumLength;
			 j++)  {
			
            crypt.add(Integer.valueOf(group.substring(j, j + 1)));
				
        
			}
        if (maximumLength < group.length())  {
			
            crypt.add(Integer.valueOf(group.substring(maximumLength, group.length())));
				
        
			}
    
		}
    StringBuilder n = new StringBuilder(crypt.size());
		
    for (Integer c : crypt)  {
		
        n.append((char)(('a' + c) - 1));
			
    
		}
    return n.toString();
		

	}


}