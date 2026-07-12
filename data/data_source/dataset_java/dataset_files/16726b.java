public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    StringBuilder builder = new StringBuilder(dest);
		
    builder.replace(dstart, dend, source.toString());
		
    return moPattern.matcher(builder.toString()).matches() ? null : "";
		

	}


}