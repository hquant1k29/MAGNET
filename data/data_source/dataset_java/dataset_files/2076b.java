public class GPTCloneBench  {

 public static void main (String [] args)  {
	try  {
		 
       Robot robot = new Robot();
			 
       Rectangle rect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
			 
       BufferedImage bi = robot.createScreenCapture(rect);
			 
       ImageIO.write(bi, "jpg", new File("D:/capturedScreenshot.jpg"));
			 
   
		} catch (AWTException e)  {
		 
       e.printStackTrace();
			 
   
		} catch (IOException e)  {
		 
       e.printStackTrace();
			 
   
		}

	}


}