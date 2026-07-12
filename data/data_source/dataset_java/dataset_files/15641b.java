public class GPTCloneBench  {

public CharSequence filter (CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    String finalTxt = String.valueOf(new StringBuilder(dest).replace(dstart, dend, source.toString()));
		
    return (!moPattern.matcher(finalTxt).matches()) ? "" : null;
		

	}


}