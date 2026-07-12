public class GPTCloneBench  {

 public static String camelCaser(String str) {
	
    str = str.toLowerCase();
		
    String[] words = str.split("_");
		
    String result = "";
		
    for (int i = 0;
		 i<words.length;
		 i++) {
		
        if (!words[i].equals("")) {
			
            result += words[i].substring(0,1).toUpperCase() + words[i].substring(1);
				
        
			}
    
		}
    return result;
		

	}


}