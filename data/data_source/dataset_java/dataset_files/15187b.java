public class GPTCloneBench  {

public static BufferedImage scale(BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = new BufferedImage(dWidth, dHeight, imageType);
		
    Graphics2D g = dbi.createGraphics();
		
    g.addRenderingHints(new RenderingHints(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY));
		
    g.drawImage(sbi, 0, 0, dWidth, dHeight, null);
		
    g.dispose();
		
    return dbi;
		

	}


}