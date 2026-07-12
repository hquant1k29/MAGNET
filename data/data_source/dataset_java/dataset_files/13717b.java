public class GPTCloneBench  {

 public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String finalText = dest.length() != 0 ? dest.subSequence(0, dstart).toString() + source.toString() + dest.subSequence(dend, dest.length()).toString() : "";
		
    Matcher matcher = moPattern.matcher(finalText);
		
    return matcher.matches() ? null : "";
		

	}


}