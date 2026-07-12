public class GPTCloneBench  {

public void type (char character)  {
	
    if (character == '@')  {
		
        doType (VK_SHIFT, VK_AT);
			
    
		} else if (character == '#')  {
		
        doType (VK_SHIFT, VK_NUMBER_SIGN);
			
    
		}

	}


}