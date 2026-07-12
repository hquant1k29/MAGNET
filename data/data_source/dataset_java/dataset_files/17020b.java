public class GPTCloneBench  {

 public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	String sStart = dest.substring(0, dstart - start);
		 
   String sInsert = source.toString();
		 
   String sEnd = dest.substring(dend - start);
		 
   String sText = sStart + sInsert + sEnd;
		
   Matcher matcher = moPattern.matcher(sText);
		 
   if (!matcher.matches()) 
      return "";
		
   else 
      return null;
		

	}


}