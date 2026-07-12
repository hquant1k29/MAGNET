public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Robot robot = new Robot();
			
        Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
			
        BufferedImage bi = robot.createScreenCapture(screenRect);
			
        ImageIO.write(bi, "jpg", new FileOutputStream("C:/imageTest.jpg"));
			
    
		} catch (AWTException | IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}