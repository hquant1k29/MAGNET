public class GPTCloneBench  {

public static void pasteString (String stringToPaste)  {
	
    Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
		
    StringSelection strSel = new StringSelection(stringToPaste);
		
    clipboard.setContents(strSel, null);
		
    robot.keyPress(KeyEvent.VK_CONTROL);
		
    robot.keyPress(KeyEvent.VK_SHIFT);
		
    robot.keyPress(KeyEvent.VK_INSERT);
		
    robot.keyRelease(KeyEvent.VK_INSERT);
		
    robot.keyRelease(KeyEvent.VK_SHIFT);
		
    robot.keyRelease(KeyEvent.VK_CONTROL);
		

	}


}