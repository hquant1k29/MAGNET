public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return source.equals(".") || source.equals(",") ? "" : dest.subSequence(dstart, dend).length()> decimalDigits ? "" : null;
		

	}


}