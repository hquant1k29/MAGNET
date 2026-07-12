public class GPTCloneBench  {

private static boolean isPermutation(String a, String b)  {
	
    if (a.length() != b.length()) return false;
		    int length = a.length();
		
    for(int i=0;
		 i<length;
		 i++)  {
		
        if(b.indexOf(a.charAt(i)) == -1) return false;
			
        b = b.substring(0, b.indexOf(a.charAt(i))) + b.substring(b.indexOf(a.charAt(i)) + 1);
			
    
		}    return true;
		

	}


}