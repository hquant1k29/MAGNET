public class GPTCloneBench  {

public void type (char character)  {
	
    if (character == '~')  {
		
        doType (VK_BACK_QUOTE);
			
    
		} else if (character == '!')  {
		
        doType (VK_SHIFT, VK_EXCLAMATION_MARK);
			
    
		}

	}


}