public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
	
    String inputText = new StringBuilder().append(dest).replace(dstart, dend, source).toString();
		
    if(!moPattern.matcher(inputText).matches()) {
		
        return "";
			
    
		}
    return null;
		

	}


}