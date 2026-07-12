public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return Arrays.asList(source.toString().split("")).contains(".") || Arrays.asList(source.toString().split("")).contains(",") ? "" : dest.subSequence(dotPos, dest.length()).length() > decimalDigits ? "" : null;
		

	}


}