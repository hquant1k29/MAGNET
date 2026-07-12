public class GPTCloneBench  {

private String capitalizer (String word)  {
	
    String [] words = word.split (" ");
		
    StringBuilder sb = new StringBuilder ();
		
    for (String w : words)  {
		
        String first = w.substring(0,1);
			
        String afterFirst = w.substring(1);
			
        sb.append(first.toUpperCase()).append(afterFirst.toLowerCase()).append(" ");
			
    
		}
    return sb.toString().trim();
		

	}


}