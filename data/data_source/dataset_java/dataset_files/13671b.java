public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return source.toString().contains(".") || source.toString().contains(",") ? "" : dest.toString().lastIndexOf(".") != -1 && dest.length() - dest.toString().lastIndexOf(".") > decimalDigits ? "" : null;
		

	}


}