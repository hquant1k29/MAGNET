public class GPTCloneBench  {

 public static String decrypt(final String msg)  {
	
    String message = "";
		
    String[] split_msg = msg.split("(#)|(\\d\\d)");
		
    for (int i = 0;
		 i < split_msg.length;
		 i++)  {
		
        if (split_msg[i] != "")  {
			
            char c = (char) (Integer.parseInt(split_msg[i]) + 'a' - 1);
				
            message += c;
				
        
			}
    
		}
    return message;
		

	}


}