public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String lsStart = "";
		
    String lsInsert = "";
		
    String lsEnd = "";
		
    String lsText = "";
		
    Matcher loMatcher = moPattern.matcher (lsText);
		
    Log.d ("debug", moPattern.toString () + ";
		;
		 Source: " + source + ", Start: " + start + ", End: " + end + ", Dest: " + dest + ", Dstart: " + dstart + ", Dend: " + dend);
		
    lsText = dest.toString ();
		
    if (lsText.length () > 0)  {
		
        lsStart = lsText.substring (0, dstart);
			
        Log.d ("debug", "Text Start: " + lsStart);
			
        if (source != "")  {
			
            lsInsert = source.toString ();
				
            Log.d ("debug", "Insert Text: " + lsInsert);
				
        
			}
        lsEnd = lsText.substring (dend);
			
        Log.d ("debug", "Text End: " + lsEnd);
			
        lsText = lsStart + lsInsert + lsEnd;
			
        Log.d ("debug", "Text Final: " + lsText);
			
    
		} 
    Log.d ("debug", "Matches: " + loMatcher.matches () + ", Text Details: " + lsText);
		
    if (! loMatcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}