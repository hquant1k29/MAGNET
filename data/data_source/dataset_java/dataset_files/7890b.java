public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Robot robo = new Robot();
			
        BufferedImage image = robo.createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
			
        ImageIO.write(image, "png", new File("C:/imageTest.png"));
			
    
		} catch (AWTException | IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}