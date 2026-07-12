public class GPTCloneBench  {

public CharSequence alternative1(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String text = dest.toString();
		
    if (text.length() > 0)  {
		
        String startText = text.substring(0, dstart);
			
        String insertText = source.toString();
			
        String endText = text.substring(dend);
			
        text = startText + insertText + endText;
			
    
		}
    if (!moPattern.matcher(text).matches())  {
		
        return "";
			
    
		}
    return null;
		

	}


}