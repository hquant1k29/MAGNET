public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	 String lsStart = String.valueOf(dest, 0, dstart);
		
   String lsInsert = source.subSequence(start, end).toString();
		
   String lsEnd = String.valueOf(dest, dend, dest.length());
		
   String lsText = lsStart + lsInsert + lsEnd;
		
   Matcher loMatcher = moPattern.matcher(lsText);
		
   if (!loMatcher.matches())
       return "";
		
   return null;
		

	}


}