public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    for (int i = start;
		 i < end;
		 i++)  {
		
        if (source.charAt(i) == ',' && dend > i) return "";
			
    
		}
    return null;
		

	}


}