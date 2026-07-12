public class GPTCloneBench  {

 public void type (CharSequence chars, int ms)  {
	
    int delayTime = 0;
		
    if (ms > 0)  {
		
        delayTime = ms;
			
    
		} 
    for (int i = 0;
		 i < chars.length();
		 i++)  {
		
        char c = chars.charAt(i);
			
        AWTKeyStroke keyStroke = getKeyStroke(c);
			
        int keyCode = keyStroke.getKeyCode();
			
        if (Character.isUpperCase(c) || keyStroke.getModifiers() == (SHIFT_DOWN_MASK + 1))  {
			
            robot.keyPress(KeyEvent.VK_SHIFT);
				
        
			}
        robot.keyPress(keyCode);
			
        robot.delay(delayTime);
			
        robot.keyRelease(keyCode);
			
        if (Character.isUpperCase(c) || keyStroke.getModifiers() == (SHIFT_DOWN_MASK + 1))  {
			
            robot.keyRelease(KeyEvent.VK_SHIFT);
				
        
			}
    
		}

	}


}