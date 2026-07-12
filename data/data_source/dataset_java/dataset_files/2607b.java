public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsStart = "";
		 
    String lsInsert = "";
		 
    String lsEnd = "";
		 
    String lsText = "";
		 
    Log.d ("debug", moPattern.toString ());
		 
    lsText = dest.toString ();
		 
    if (lsText.length () > 0)  {
		
        lsStart = lsText.substring (0, dstart);
			 
        if (source != "")  {
			
             lsInsert = source.toString ();
				 
        
			}
        lsEnd = lsText.substring (dend);
			 
        lsText = lsStart + lsInsert + lsEnd;
			 
        Log.d ("debug", "lsText  : " + lsText);
			
    
		} 
    Matcher loMatcher = moPattern.matcher (lsText);
		 
    if (! loMatcher.matches ())  {
		 
        Log.d ("debug", "Text does not match regex: " + lsText);
			 
        return "";
			 
    
		} 
    return null;
		 

	}


}