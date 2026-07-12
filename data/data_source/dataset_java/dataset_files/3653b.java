public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String start = "";
		
    String insert = "";
		
    String end = "";
		
    String text = "";
		
    Log.d ("debug", moPattern.toString ());
		
    Log.d ("debug", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    text = dest.toString ();
		
    if (text.length () > 0)  {
		
        start = text.substring (0, dstart);
			
        Log.d ("debug", "start : " + start);
			
        if (source != "")  {
			
            insert = source.toString ();
				
            Log.d ("debug", "insert: " + insert);
				
        
			}
        end = text.substring (dend);
			
        Log.d ("debug", "end   : " + end);
			
        text = start + insert + end;
			
        Log.d ("debug", "text  : " + text);
			
    
		}
    Matcher matcher = moPattern.matcher (text);
		
    Log.d ("debug", "matcher.matches(): " + matcher.matches () + ", text: " + text);
		
    if (! matcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}