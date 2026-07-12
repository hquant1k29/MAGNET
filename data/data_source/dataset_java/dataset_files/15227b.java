public class GPTCloneBench  {

public static BufferedImage scale(BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = new BufferedImage(dWidth, dHeight, imageType);
		
    Graphics2D g = dbi.createGraphics();
		
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g.drawImage(sbi, 0, 0, dWidth, dHeight, null);
		
    g.dispose();
		
    return dbi;
		

	}


}