public class GPTCloneBench  {

public CharSequence filter(CharSequence s, int start, int end, Spanned dest, int dstart, int dend)  {
	
    if (s == null) return null;
		
    if (!Pattern.compile("[a-zA-Z0-9 ]+").matcher(dest).matches()) return "";
		
    if (start > end)  {
		
        int temp = start;
			
        start = end;
			
        end = temp;
			
    
		}
    return s.subSequence(start, end);
		

	}


}