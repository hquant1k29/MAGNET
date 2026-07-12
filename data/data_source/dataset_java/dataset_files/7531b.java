public class GPTCloneBench  {

 public void replaceText (int start, int end, String text)  {
	
    String oldValue = getText ();
		    // Check for any special characters
    if ( text.equals(text.replaceAll("[^A-Za-z0-9]]","")) ) {
		
 
        super.replaceText (start, end, text);
			
    
		}    // Check for text length
    if (text.length() > 2)  {
		
        setText (oldValue);
			
    
		}

	}


}