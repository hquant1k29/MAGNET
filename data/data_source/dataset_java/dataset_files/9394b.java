public class GPTCloneBench  {

  public static void type (String characters)  {
	
    Clipboard clipboard = Toolkit.getDefaultToolkit ().getSystemClipboard ();
		
    StringSelection stringSelection = new StringSelection (characters);
		
    clipboard.setContents (stringSelection, clipboardOwner);
		
    robot.mousePress (InputEvent.BUTTON1_MASK);
		
    robot.mouseRelease(InputEvent.BUTTON1_MASK);
		
    robot.delay(500);
		

	} 


}