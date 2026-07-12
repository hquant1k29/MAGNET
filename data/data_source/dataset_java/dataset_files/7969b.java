public class GPTCloneBench  {

 public void replaceSelection (String text)  {
	
        String oldValue = getText ();
		        Pattern pattern = Pattern.compile("^[A-Za-z0-9_&\\\\!$%;
		:'\"(),./?\\[\\]*-]+$");
		
        Matcher matcher = pattern.matcher(text);
		        if(matcher.matches())  {
		
           super.replaceSelection (text);
			 
        
		}
        if (getText ().length () > 2)  {
		
            setText (oldValue);
			
        
		}

	}


}