public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String beginning = "";
		
    String insertion = "";
		
    String end = "";
		
    String wholeText = "";
		
    Log.d ("debug", moPattern.toString ());
		
    Log.d ("debug", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    wholeText = dest.toString ();
		
    if (wholeText.length () > 0)  {
		
        beginning = wholeText.substring (0, dstart);
			
        Log.d ("debug", "beginning : " + beginning);
			
        if (source != "")  {
			
            insertion = source.toString ();
				
            Log.d ("debug", "insertion: " + insertion);
				
        
			}
        end = wholeText.substring (dend);
			
        Log.d ("debug", "end   : " + end);
			
        wholeText = beginning + insertion + end;
			
        Log.d ("debug", "wholeText  : " + wholeText);
			
    
		}
    Matcher newMatcher = moPattern.matcher (wholeText);
		
    Log.d ("debug", "newMatcher.matches(): " + newMatcher.matches () + ", wholeText: " + wholeText);
		
    if (! newMatcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}