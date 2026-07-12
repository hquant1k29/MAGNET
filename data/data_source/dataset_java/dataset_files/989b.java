public class GPTCloneBench  {

 public static String shuffle(String text) 
 {
	 
    char[] ch = text.toCharArray();
		 
       
    for (int i = 0;
		 i < ch.length;
		 i++)  
     {
		 
        int j = (int)(Math.random() * ch.length);
			 
           
        char temp = ch[i];
			 
        ch[i] = ch[j];
			 
        ch[j] = temp;
			 
    
		} 
       
    String res = String.valueOf(ch);
		 
    return res;
		 

	} 


}