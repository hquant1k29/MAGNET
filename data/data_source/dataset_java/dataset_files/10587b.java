public class GPTCloneBench  {

   
public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
   return source.chars().filter(ch -> ch == '.' || ch == ',').findAny().isPresent() ? "" : dest.chars().filter(ch -> ch == '.').mapToObj(ch -> (char) ch).count() > decimalDigits ? "" : null;
		

	}


}