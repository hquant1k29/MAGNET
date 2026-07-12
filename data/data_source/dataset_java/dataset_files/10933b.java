public class GPTCloneBench  {

public String startOz(String str)  {
	
            int len = str.length();
		
            
            if (len >= 2)  {
		
                char firstChar = str.charAt(0);
			
                char secondChar = str.charAt(1);
			                if (firstChar == 'o' && secondChar == 'z')  {
			
                return "oz";
				
                
			} else if (firstChar == 'o')  {
			
                return "o";
				
                
			} else if (secondChar == 'z')  {
			
                return "z";
				
                
			}
            
		} else if (len == 1)  {
		
                return str.charAt(0) == 'o' ? "o" : "";
			
            
		}            return "";
		

	}


}