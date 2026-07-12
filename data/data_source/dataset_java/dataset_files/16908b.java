public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String lsStart = "";
		 
    String lsInsert = "";
		 
    String lsEnd = "";
		 
    String lsText = "";
		
    Log.d("debug", moPattern.toString());
		
    Log.d("debug", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
    lsText = dest.substring(0, dstart)+ source.substring(start, end) + dest.substring(dend, dest.length());
		
    Matcher loMatcher = moPattern.matcher(lsText);
		
    Log.d("debug", "loMatcher.matches(): " + loMatcher.matches() + ", lsText: " + lsText);
		
    if (! loMatcher.matches())
        return "";
		
    return null;
		

	}


}