public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	if(source.length() > 0) {
		
        String sText = dest.substring(0, dstart) +
                        source + 
                        dest.substring(dend);
			 
        Matcher matcher = moPattern.matcher(sText);
			 
        if (!matcher.matches()) 
            return "";
			
        else 
            return null;
			 
    
		} else  {
		 
        Matcher matcher = moPattern.matcher(dest);
			 
        if (!matcher.matches()) 
            return "";
			
        else 
            return null;
			 
    
		}

	}


}