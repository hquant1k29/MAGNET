public class GPTCloneBench  {

public CharSequence filter(CharSequence src, int s, int e, Spanned d, int ds, int de)  {
	
    int dp=-1, len=d.length();
		
    for(int i=0;
		i<len;
		i++) {
		 
        char c=d.charAt(i);
			
        if(c=='.'||c==',') {
			dp=i;
				break;
			}
    
		}
    if(dp>=0) {
		
        if(src.equals(".")||src.equals(",")) return "";
			
        if(de<=dp) return null;
			
        if(len-dp>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}