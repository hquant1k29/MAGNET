public class GPTCloneBench  {

public static void type (String characters)  {
	
    Clipboard clipboard = Toolkit.getDefaultToolkit ().getSystemClipboard ();
		
    StringSelection stringSelection = new StringSelection (characters);
		
    clipboard.setContents (stringSelection, clipboardOwner);
		
    robot.enter ();
		
    robot.paste ();
		
    robot.enter ();
		

	}


}