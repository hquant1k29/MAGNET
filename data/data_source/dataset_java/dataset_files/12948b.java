public class GPTCloneBench  {

public static void main(String[] args) throws Exception  {
	
    Robot robot = new Robot();
		
    Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
		
    BufferedImage bi = robot.createScreenCapture(screenRect);
		
    Files.write(Paths.get("C:/imageTest.jpg"), ((DataBufferByte) bi.getRaster().getDataBuffer()).getData());
		

	}


}