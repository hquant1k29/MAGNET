public class GPTCloneBench  {

public CharSequence filter (CharSequence iSource, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String startStr = dest.subSequence(0, dstart).toString();
		
    String replacement = (iSource != null) ? iSource.subSequence(start, end).toString() : "";
		
    String endStr = dest.subSequence(dend, dest.length()).toString();
		
    String newText = startStr + replacement + endStr;
		
    Pattern testPattern = Pattern.compile("^\\w*$");
		
    Matcher matcher = testPattern.matcher(newText);
		
    boolean isMatch = matcher.matches();
		
    if (!isMatch) return "";
		
    return null;
		

	}


}