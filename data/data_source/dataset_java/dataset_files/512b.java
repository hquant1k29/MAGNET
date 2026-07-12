public class GPTCloneBench  {

 public void type (CharSequence chars, int ms)  {
	ms = ms > 0 ? ms : 0;
		
    for (int i = 0, len = chars.length ();
		
    i < len;
		 i ++)  {
		
        char c = chars.charAt (i);
			
        int keyCode = Keyboard.getExtendedKeyCodeForChar(c);
			
        boolean shift = Character.isUpperCase(c);
			
        if (shift)  {
			
            robot.keyPress(KeyEvent.VK_SHIFT);
				
        
			}
        robot.keyPress(keyCode);
			
        robot.keyRelease(keyCode);
			
        if (shift)  {
			
            robot.keyRelease(KeyEvent.VK_SHIFT);
				
        
			}
        if (ms > 0)  {
			
            robot.delay(ms);
				
        
			}
    
		}

	}


}