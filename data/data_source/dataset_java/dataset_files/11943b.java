public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    int dot=-1, length=dest.length();
		
    for(int i=0;
		i<length;
		i++) {
		
        char c=dest.charAt(i);
			
        if(c=='.'||c==',') {
			dot=i;
				break;
			}
    
		}
    if(dot>=0) {
		
        if(source.equals(".")||source.equals(",")) return "";
			
        if(dend<=dot) return null;
			
        if(length-dot>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}