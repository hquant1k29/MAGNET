public class GPTCloneBench  {

public CharSequence filter(CharSequence src, int strt, int en, Spanned dst, int dstrt, int den)  {
	
    int dp=-1, l = dst.length();
		 
    for(int i=0;
		 i<l;
		 i++) {
		
        char c = dst.charAt(i);
			
        if(c=='.'||c==',') {
			dp=i;
				 break;
			}
    
		}
    if(dp>=0) {
		
        if(src.equals(".")||src.equals(",")) return "";
			
        if(den<=dp) return null;
			
        if(l-dp>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}