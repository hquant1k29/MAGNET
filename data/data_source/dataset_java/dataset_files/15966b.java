public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String sText = dest.substring(0, start) + source + dest.substring(end);
		 
   Matcher matcher = moPattern.matcher(sText);
		 
   if (!matcher.matches())
      return "";
		
   else 
      return null;
		  

	}


}