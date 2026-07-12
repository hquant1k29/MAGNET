public class GPTCloneBench  {

private static String decrypt(final String s)  {
	
    String[] arr = s.split("#");
		
    StringBuilder sb = new StringBuilder();
		
    for(String group : arr)  {
		
        int pivot = group.length() > 2 ? group.length() - 2 : group.length();
			
        for(int i = 0;
			 i < pivot;
			 i++)  {
			
            sb.append((char)(Integer.parseInt(group.substring(i, i + 1)) + 96));
				
        
			}
        if(pivot < group.length())  {
			
            sb.append((char)(Integer.parseInt(group.substring(pivot)) + 96));
				
        
			}
    
		}
    return sb.toString();
		

	}


}