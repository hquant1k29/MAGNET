public class GPTCloneBench  {

public static void main(String[] args) throws AWTException, IOException  {
	
    Robot robot = new Robot();
		
    Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
		
    BufferedImage bi = robot.createScreenCapture(screenRect);
		
    File output = new File("C:/imageTest.jpg");
		
    ImageIO.write(bi, "jpg", output);
		

	}


}