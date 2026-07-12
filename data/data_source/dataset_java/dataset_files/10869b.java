public class GPTCloneBench  {

private String capitalize (String s)  {
	
    if (s == null || s.length() == 0)  {
		
      return "";
			
    
		} 
    String firstLetter = s.substring(0, 1);
		
    return (firstLetter.equals(firstLetter.toUpperCase()) ? s : firstLetter.toUpperCase() + s.substring(1));
		

	}


}