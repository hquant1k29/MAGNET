public class GPTCloneBench  {

public static void main (String [] args)  {
	
    try  {
		
        ScreenCapture sc = new ScreenCapture ();
			
        BufferedImage bi = sc.capture (new Rectangle (Toolkit.getDefaultToolkit ().getScreenSize ()));
			
        ImageIO.write (bi, "jpg", new File ("C:/imageTest.jpg"));
			
    
		} catch (AWTException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}