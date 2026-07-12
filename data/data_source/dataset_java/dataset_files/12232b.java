public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String sText = source + dest.substring(start, dstart) + dest.substring(dend);
		
   Matcher matcher = moPattern.matcher(sText);
		
   if (!matcher.matches()) 
        return "";
		 
   else
        return null;
		 

	}


}