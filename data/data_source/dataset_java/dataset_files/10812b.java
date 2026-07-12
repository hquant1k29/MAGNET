public class GPTCloneBench  {

 public String startOz (String str)  {
	
    if(str == null || str.length() == 0)  {
		
        return "";
			
    
		}
    StringBuilder sb = new StringBuilder();
		
    if(str.charAt(0) == 'o')  {
		
        sb.append('o');
			
    
		}
    if(str.length() > 1 && str.charAt(1) == 'z')  {
		
        sb.append('z');
			
    
		}
    return sb.toString();
		

	}


}