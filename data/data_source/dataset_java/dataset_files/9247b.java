public class GPTCloneBench  {

 public static void main (String [] args)  {
	try  {
		 
        Robot robot = new Robot();
			 
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
			 
        Rectangle rect = new Rectangle(dimension);
			 
        BufferedImage bi = robot.createScreenCapture(rect);
			 
        ImageIO.write(bi, "JPG", new File("D:/screenshot.jpg"));
			 
    
		} catch (AWTException ex)  {
		 
        ex.printStackTrace();
			 
    
		} catch (IOException ex)  {
		 
        ex.printStackTrace();
			 
    
		}

	}


}