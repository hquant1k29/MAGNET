public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	if(source.length() > 0) {
		
        String sStart = dest.substring(0, dstart);
			 
        String sInsert = source.toString();
			 
        String sEnd = dest.substring(dend);
			 
        String sText = sStart + sInsert + sEnd;
			 
        Matcher matcher = moPattern.matcher(sText);
			 
        if(!matcher.matches()) 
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