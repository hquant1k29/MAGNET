public class GPTCloneBench  {

public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend)  {
	
    boolean found = false;
		 
    for(char c : dest.toString().toCharArray())  {
		
        if (c == '.' || c == ',')  {
			
            found = true;
				 break;
				
        
			}
    
		}
    if(found && (source.equals(".") || source.equals(","))) return "";
		
    if(found && dend <= dest.toString().indexOf(".") && dest.length() - dest.toString().indexOf(".") > decimalDigits) return "";
		
    return null;
		

	}


}