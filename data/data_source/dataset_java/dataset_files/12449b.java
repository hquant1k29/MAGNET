public class GPTCloneBench  {

 public static String shuffle (String text) 
 {
	 
    char[] tmp = text.toCharArray();
		 
     
    int index;
		 
    char temp;
		
     
    Random rand = new Random();
		 
    for (int i = tmp.length - 1;
		 i > 0;
		 i--) 
     {
		 
        index = rand.nextInt(i + 1);
			 
        temp = tmp[index];
			 
        tmp[index] = tmp[i];
			 
        tmp[i] = temp;
			 
    
		} 
     
    return String.valueOf(tmp);
		 

	} 


}