public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return Stream.of(source.toString().split("")).anyMatch(s -> s.equals(".") || s.equals(",")) ? "" : dest.toString().split("\\.")[1].length() > decimalDigits ? "" : null;
		

	}


}