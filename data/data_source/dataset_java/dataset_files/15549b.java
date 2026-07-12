public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dotPos = dest.toString().contains(".") ? dest.toString().indexOf(".") : dest.toString().indexOf(",");
		
    if (dotPos!=-1 && source.equals(".") || source.equals(",")) return "";
		
    if (dotPos!=-1 && dend <= dotPos && dest.length() - dotPos > decimalDigits) return "";
		
    return null;
		

	}


}