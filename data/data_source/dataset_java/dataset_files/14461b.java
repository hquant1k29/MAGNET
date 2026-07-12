public class GPTCloneBench  {

  
public CharSequence filter(CharSequence source, int s, int e, Spanned dest, int ds, int de)  {
	
   int dot=-1, l=dest.length();
		
   for(int i=0;
		i<l;
		i++) {
		
       char c=dest.charAt(i);
			
       if(c=='.'||c==',') {
			dot=i;
				break;
			}
   
		}
   if(dot>=0) {
		 
      if(source.equals(".")||source.equals(",")) return "";
			
      if(de<=dot) return null;
			
      if(l-dot>decimalDigits) return "";
			
    
		}
    return null;
		

	}


}