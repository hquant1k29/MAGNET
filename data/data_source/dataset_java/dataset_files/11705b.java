public class GPTCloneBench  {

 public String startOz(String str)  {
	
    String result = "";
		
    for(int i = 0;
		 i < str.length() && i < 2;
		 i++) {
		 // limiting length to 2 characters
        if(i == 0 && str.charAt(i) == 'o') result += 'o';
			
        else if(i == 1 && str.charAt(i) == 'z') result += 'z';
			
    
		}
    return result;
		

	}


}