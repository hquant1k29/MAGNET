public class GPTCloneBench  {

private String join (String [] input, String separator)  {
	
    StringBuilder sb = new StringBuilder ();
		
    for (String value : input)  {
		
        sb.append (value);
			
        sb.append (separator);
			
    
		}
    int length = sb.length ();
		
    if (length > 0)  {
		
        sb.setLength (length - separator.length ());
			
    
		}
    return sb.toString ();
		

	}


}