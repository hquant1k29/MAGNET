public class GPTCloneBench  {

 public String startOz (String str)  {
	
    String result = "";
		
    for(int i=0;
		 i<Math.min(str.length(), 2);
		 i++)  {
		
       char c = str.charAt(i);
			
       if (c == 'o' || c == 'z') result += c;
			
    
		}
    return result;
		

	}


}