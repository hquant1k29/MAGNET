public class GPTCloneBench  {

 public void replaceText (int start, int end, String text)  {
	
    String oldValue = getText ();
		    // Special character exclusion
    if ( text.matches("[A-Za-z0-9]]") ) {
		
 
        super.replaceText (start, end, text);
			
    
		}    // Reset to old value if text length greater than 2
    if (text.length() > 2)  {
		
        setText (oldValue);
			
    
		}

	}


}