public class GPTCloneBench  {

public static void main(String[] args)  {
	
    try  {
		
        Robot robot = new Robot();
			
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
			
        BufferedImage bi = robot.createScreenCapture(new Rectangle(0,0, screenSize.width, screenSize.height));
			
        File outputfile = new File("C:/imageTest.jpg");
			
        ImageIO.write(bi, "jpg", outputfile);
			
    
		} catch (AWTException|IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}