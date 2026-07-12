public class GPTCloneBench  {

public void type (char character)  {
	
    if (character == ')')  {
		
        doType (VK_RIGHT_PARENTHESIS);
			
    
		} else if (character == '_')  {
		
        doType (VK_SHIFT, VK_UNDERSCORE);
			
    
		}

	}


}