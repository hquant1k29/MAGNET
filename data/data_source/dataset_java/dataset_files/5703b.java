public class GPTCloneBench  {

public static String center(String str, int len, char ch)  {
	
    if (str == null || len <= str.length()) {
		
        return str;
			
    
		}
    StringBuilder stb = new StringBuilder(len);
		
    
    int place = (len - str.length()) / 2;
		
    
    for(int i = 0;
		 i < place;
		 i++) {
		
        stb.append(ch);
			
    
		}
    stb.append(str);
		
    while(stb.length() < len) {
		
        stb.append(ch);
			
    
		}
    return stb.toString();
		

	}


}