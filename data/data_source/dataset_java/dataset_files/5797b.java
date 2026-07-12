public class GPTCloneBench  {

public static void main (String [] args)  {
	
    String windowName = "Document - WordPad";
		
    int [] rect;
		
    try  {
		
        rect = GetWindowRect.getRect (windowName);
			
        System.out.printf ("The corner locations for the window \"%s\" are %s", windowName, Arrays.toString (rect));
			
    
		} catch (GetWindowRectException ge)  {
		
         System.out.printf ("The corner locations for the window \"%s\" could not be found due to an error.\n", windowName);
			
         ge.printStackTrace ();
			
    
		}

	}


}