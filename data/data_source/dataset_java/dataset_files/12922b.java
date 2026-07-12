public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = -1;
		
    for (int i = 0;
		 i < dest.length();
		 i++)
        if ((dest.charAt(i) == '.' || dest.charAt(i) == ',') && dotPos++ == -1) 
            if (source.equals(".") || source.equals(",") || dend <= i || dest.length() - i > decimalDigits) 
                return "";
		
    return null;
		

	}


}