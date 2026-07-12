public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	char[] lsStart = new char[dstart], lsInsert = new char[end-start], lsEnd = new char[dest.length()-dend];
		
   dest.subSequence(0, dstart).getChars(0, dstart-1, lsStart, 0);
		
   source.subSequence(start, end).getChars(0, end-start-1, lsInsert, 0);
		
   dest.subSequence(dend, dest.length()).getChars(0, dest.length()-dend-1, lsEnd, 0);
		
   String lsText = new String(lsStart) + new String(lsInsert) + new String(lsEnd);
		
   Matcher loMatcher = moPattern.matcher(lsText);
		
   if (!loMatcher.matches())
       return "";
		
   return null;
		

	}


}