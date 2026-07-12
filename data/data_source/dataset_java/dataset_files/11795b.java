public class GPTCloneBench  {

 boolean isPalindrome (String s)  {
	
   String revString = "";
		
    for (int i=s.length()-1;
		i>=0;
		i--) {
		
        revString = revString + s.charAt(i);
			
    
		}
    if(revString.equals(s)) {
		
        return true;
			
    
		}
    else {
		
        return false;
			
    
		}

	}


}