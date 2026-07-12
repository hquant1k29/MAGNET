public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String strStart = "";
		
    String strInsert = "";
		
    String strEnd = "";
		
    String strText = "";
		
    Log.d ("debug", moPattern.toString ());
		
    Log.d ("debug", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    strText = dest.toString ();
		
    if (strText.length () > 0)  {
		
        strStart = strText.substring (0, dstart);
			
        Log.d ("debug", "strStart : " + strStart);
			
        if (source != "")  {
			
            strInsert = source.toString ();
				
            Log.d ("debug", "strInsert: " + strInsert);
				
        
			}
        strEnd = strText.substring (dend);
			
        Log.d ("debug", "strEnd   : " + strEnd);
			
        strText = strStart + strInsert + strEnd;
			
        Log.d ("debug", "strText  : " + strText);
			
    
		}
    Matcher matcher = moPattern.matcher (strText);
		
    Log.d ("debug", "matcher.matches(): " + matcher.matches () + ", strText: " + strText);
		
    if (! matcher.matches ())  {
		
        return "";
			
    
		}
    return null;
		

	}


}