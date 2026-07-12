public class GPTCloneBench  {

 
public CharSequence filter(CharSequence s, int st, int e, Spanned d, int dst, int de)  {
	
    int dp=-1, length=d.length();
		
    for(int i=0;
		i<length;
		i++) {
		
        char ch=d.charAt(i);
			
        if(ch=='.'||ch==',') {
			dp=i;
				break;
			}
    
		}
    if(dp>=0) {
		
        if(s.equals(".")||s.equals(",")) return "";
			
        if(de<=dp) return null;
			
        if(length-dp>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}