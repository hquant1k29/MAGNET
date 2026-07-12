public class GPTCloneBench  {

public static BufferedImage scale(BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    Image tmp = sbi.getScaledInstance(dWidth, dHeight, Image.SCALE_SMOOTH);
		
    BufferedImage dbi = new BufferedImage(dWidth, dHeight, imageType);
		
    Graphics2D g2d = dbi.createGraphics();
		
    g2d.drawImage(tmp, 0, 0, null);
		
    g2d.dispose();
		
    return dbi;
		

	}


}