public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return !(source.charAt(0) != '.' && source.charAt(0) != ',') ? "" : dest.length() - dest.toString().indexOf(".") > decimalDigits ? "" : null;
		

	}


}