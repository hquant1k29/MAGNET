public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String lsText = dest.toString().substring(0, dstart) + source.subSequence(start, end).toString() + dest.toString().substring(dend);
		
   Matcher loMatcher = moPattern.matcher(lsText);
		
   if (!loMatcher.matches())
         return "";
		
   return null;
		

	}


}