public class GPTCloneBench  {

public void type (CharSequence chars, int ms)  {
	
    ms = Math.max(ms, 0);
		
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        char c = chars.charAt(i);
			
        AWTKeyStroke keyStroke = getKeyStroke(c);
			
        int keyCode = keyStroke.getKeyCode();
			
        boolean shift = Character.isUpperCase(c) || keyStroke.getModifiers() == (SHIFT_DOWN_MASK + 1);
			
        try  {
			
            if (shift) 
                robot.keyPress(KeyEvent.VK_SHIFT);
				
            robot.keyPress(keyCode);
				
            robot.keyRelease(keyCode);
				
        
			} finally  {
			
            if (shift)
                robot.keyRelease(KeyEvent.VK_SHIFT);
				
            if (ms > 0)
                robot.delay(ms);
				
        
			}        
    
		}

	}


}