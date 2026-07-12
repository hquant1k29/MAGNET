public class GPTCloneBench  {

 public static void main (String [] args)  {
	try  {
		 
       Robot robot = new Robot();
			 
       Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
			 
       Rectangle captureRect = new Rectangle(0, 0, screenSize.width, screenSize.height);
			 
       BufferedImage bi = robot.createScreenCapture(captureRect);
			 
       ImageIO.write(bi, "jpg", new File("/Users/example/Desktop/screenshot.jpg"));
			 
   
		} catch (AWTException e)  {
		 
       e.printStackTrace();
			 
   
		} catch (IOException e)  {
		 
       e.printStackTrace();
			 
   
		}

	}


}