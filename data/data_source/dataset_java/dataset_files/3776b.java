public class GPTCloneBench  {

 public void type (CharSequence chars, int ms)  {
	
    ms = ms > 0 ? ms : 0;
		
    for (int i = 0, len = chars.length ();
		
    i < len;
		 i ++)  {
		
        char c = chars.charAt (i);
			
        AWTKeyStroke keyStroke = getKeyStroke (c);
			
        int keyCode = keyStroke.getKeyCode ();
			
        boolean ctrl = Character.isUpperCase (c) || keyStroke.getModifiers () == (CTRL_DOWN_MASK + 1);
			
        if (ctrl)  {
			
            robot.keyPress (KeyEvent.VK_CTRL);
				
        
			}
        robot.keyPress (keyCode);
			
        robot.keyRelease (keyCode);
			
        if (ctrl)  {
			
            robot.keyRelease (KeyEvent.VK_CTRL);
				
        
			}
        if (ms > 0)  {
			
            robot.delay (ms);
				
        
			}
    
		}

	}


}