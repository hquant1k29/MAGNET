public class GPTCloneBench  {

 public void type (CharSequence chars, int ms)  {
	ms = Math.max(0, ms);
		
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        char c = chars.charAt(i);
			
        AWTKeyStroke keyStroke = getKeyStroke(c);
			
        int keyCode = keyStroke.getKeyCode();
			
        boolean isCapital = Character.isUpperCase(c);
			
        boolean shift = isCapital || keyStroke.getModifiers() == (SHIFT_DOWN_MASK + 1);
			
        if (shift)  {
			
            robot.keyPress(KeyEvent.VK_SHIFT);
				
        
			}
        robot.keyPress(keyCode);
			
        robot.keyRelease(keyCode);
			
        if (shift)  {
			
            robot.keyRelease(KeyEvent.VK_SHIFT);
				
        
			}
        robot.delay(ms);
			
    
		}

	}


}