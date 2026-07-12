public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String sText = dest.substring(0, dstart) + source + dest.substring(dend);
		 
   Matcher match = moPattern.matcher(sText);
		
   if (!match.matches())   
      return "";
		
   else
      return null;
		

	}


}