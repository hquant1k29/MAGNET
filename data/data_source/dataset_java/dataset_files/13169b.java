public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int len = dest.length();
		
    int dotPos = dest.toString().contains(".") ? dest.toString().indexOf(".") : dest.toString().contains(",") ? dest.toString().indexOf(",") : -1;
		
    if (dotPos >= 0 && (source.equals(".") || source.equals(",") || dend <= dotPos || len - dotPos > decimalDigits)) 
        return "";
		
    return null;
		

	}


}