public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsStart = "";
		
    String lsInsert = "";
		
    String lsEnd = "";
		
    String lsText = "";
		
    Log.v ("verbose", moPattern.toString ());
		
    Log.v ("verbose", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    lsText = dest.toString ();
		
    if (lsText.length () > 0)  {
		
        lsStart = lsText.substring (0, dstart);
			
        Log.v ("verbose", "lsStart : " + lsStart);
			
        if (source != "")  {
			
            lsInsert = source.toString ();
				
            Log.v ("verbose", "lsInsert: " + lsInsert);
				
        
			}
        lsEnd = lsText.substring (dend);
			
        Log.v ("verbose", "lsEnd   : " + lsEnd);
			
        lsText = lsStart + lsInsert + lsEnd;
			
        Log.v ("verbose", "lsText  : " + lsText);
			
    
		}
    Matcher loMatcher = moPattern.matcher (lsText);
		
    Log.v ("verbose", "loMatcher.matches(): " + loMatcher.matches () + ", lsText: " + lsText);
		
    if (! loMatcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}