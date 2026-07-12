public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsStart = "";
		
    String lsInsert = "";
		
    String lsEnd = "";
		
    String lsText = "";
		
    Log.i ("info", moPattern.toString ());
		
    Log.i ("info", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    lsText = dest.toString ();
		
    if (lsText.length () > 0)  {
		
        lsStart = lsText.substring (0, dstart);
			
        Log.i ("info", "lsStart : " + lsStart);
			
        if (source != "")  {
			
            lsInsert = source.toString ();
				
            Log.i ("info", "lsInsert: " + lsInsert);
				
        
			}
        lsEnd = lsText.substring (dend);
			
        Log.i ("info", "lsEnd   : " + lsEnd);
			
        lsText = lsStart + lsInsert + lsEnd;
			
        Log.i ("info", "lsText  : " + lsText);
			
    
		}
    Matcher loMatcher = moPattern.matcher (lsText);
		
    Log.i ("info", "loMatcher.matches(): " + loMatcher.matches () + ", lsText: " + lsText);
		
    if (! loMatcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}