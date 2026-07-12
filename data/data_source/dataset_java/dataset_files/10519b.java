public class GPTCloneBench  {

  
public CharSequence filter(CharSequence seq, int s, int e, Spanned d, int ds, int de)  {
	
    int dot=-1, l=d.length();
		
    for(int i=0;
		i<l;
		i++) {
		
        char c=d.charAt(i);
			
        if(c=='.'||c==',') {
			dot=i;
				break;
			}
    
		}
    if(dot>=0) {
		
       if(seq.equals(".")||seq.equals(",")) return "";
			
       if(de<=dot) return null;
			
       if(l-dot>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}