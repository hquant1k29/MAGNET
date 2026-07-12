public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return source.toString().matches("[.,]") ? "" : dest.length() - dest.toString().indexOf(".") > decimalDigits ? "" : null;
		

	}


}