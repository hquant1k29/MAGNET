public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	StringBuilder sb = new StringBuilder(dest);
		
   sb.replace(dstart, dend, source.subSequence(start, end).toString());
		
   String lsText = sb.toString();
		
   Matcher loMatcher = moPattern.matcher(lsText);
		
   if (!loMatcher.matches())
       return "";
		
   return null;
		

	}


}