public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String lsStart = "";
		 String lsInsert = "";
		 String lsEnd = "";
		 String lsText = "";
		
   Log.d("debug", moPattern.toString());
		
   Log.d("debug", "source: " + source + ", start: " + start + ", end:" + end + ", dest: " + dest + ", dstart: " + dstart + ", dend: " + dend);
		
   if (dest.length() > 0)  {
		
       lsStart = dest.subSequence(0, dstart).toString();
			
       Log.d("debug", "lsStart : " + lsStart);
			
       if (end - start > 0)  {
			
           lsInsert = source.subSequence(start, end).toString();
				
           Log.d("debug", "lsInsert: " + lsInsert);
				
       
			}
       lsEnd = dest.subSequence(dend, dest.length()).toString();
			
       Log.d("debug", "lsEnd   : " + lsEnd);
			
       lsText = lsStart + lsInsert + lsEnd;
			
       Log.d("debug", "lsText  : " + lsText);
			
   
		}
   Matcher loMatcher = moPattern.matcher(lsText);
		
   Log.d("debug", "loMatcher.matches(): " + loMatcher.matches() + ", lsText: " + lsText);
		
   if (! loMatcher.matches())
       return "";
		
   return null;
		

	}


}