public class GPTCloneBench  {

 public void type (CharSequence chars, int ms)  {
	
    if (ms < 0)  {
		
        ms = 0;
			
    
		}
    for (int i = 0, len = chars.length ();
		 i < len;
		 i ++)  {
		
        char c = chars.charAt (i);
			
        AWTKeyStroke keyStroke = getKeyStroke (c);
			
        int keyCode = keyStroke.getKeyCode ();
			
        if (Character.isUpperCase (c) || keyStroke.getModifiers () == (SHIFT_DOWN_MASK + 1))  {
			
            robot.keyPress (KeyEvent.VK_SHIFT);
				
        
			}
        robot.keyPress (keyCode);
			
        robot.delay(ms);
			
        robot.keyRelease (keyCode);
			
        if (Character.isUpperCase (c) || keyStroke.getModifiers () == (SHIFT_DOWN_MASK + 1))  {
			
            robot.keyRelease(KeyEvent.VK_SHIFT);
				
        
			}
    
		}

	}


}