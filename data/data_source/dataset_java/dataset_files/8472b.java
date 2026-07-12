public class GPTCloneBench  {

 public static void main (String [] args)  {
	try  {
		 
        Robot robot = new Robot();
			 
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
			 
        Rectangle captureRect = new Rectangle(0, 0, dim.width, dim.height);
			 
        BufferedImage bi = robot.createScreenCapture(captureRect);
			 
        ImageIO.write(bi, "jpg", new File("/Users/example/Desktop/images.jpg"));
			 
    
		} catch (AWTException e)  {
		 
        e.printStackTrace();
			 
    
		} catch (IOException e)  {
		 
        e.printStackTrace();
			 
    
		}

	}


}