public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return !source.toString().replaceAll("[.,]", "").equals(source.toString()) ? "" : dest.subSequence(dotPos, dest.length()).length() > decimalDigits ? "" : null;
		

	}


}