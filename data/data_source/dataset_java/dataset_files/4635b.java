public class GPTCloneBench  {

public static void main (String [] args)  {
	
    try  {
		
        DesktopScreenshot ds = new DesktopScreenshot ();
			
        BufferedImage bi = ds.takeScreenshot (new Rectangle (Toolkit.getDefaultToolkit ().getScreenSize ()));
			
        ImageIO.write (bi, "jpg", new File ("C:/imageTest.jpg"));
			
    
		} catch (AWTException e)  {
		
        e.printStackTrace ();
			
    
		} catch (IOException e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}