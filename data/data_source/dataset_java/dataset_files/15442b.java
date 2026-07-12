public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String lsText = dest.toString().replace(dest.toString().substring(dstart,dend), source.subSequence(start, end).toString());
		
   Matcher loMatcher = moPattern.matcher(lsText);
		
   if (! loMatcher.matches())
       return "";
		
   return null;
		

	}


}