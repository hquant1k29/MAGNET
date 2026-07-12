public class GPTCloneBench  {

 public static void main (String [] args)  {
	try  {
		 
        Robot robot = new Robot();
			 
        Rectangle captureRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
			 
        BufferedImage bi = robot.createScreenCapture(captureRect);
			 
        ImageIO.write(bi, "jpg", new File("C:/screenshot.jpg"));
			 
    
		} catch (AWTException e)  {
		 
        e.printStackTrace();
			 
    
		} catch (IOException e)  {
		 
        e.printStackTrace();
			 
    
		}

	}


}