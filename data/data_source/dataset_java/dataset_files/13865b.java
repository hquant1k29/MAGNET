public class GPTCloneBench  {

public static BufferedImage scale(BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    Image scaledImg = sbi.getScaledInstance(dWidth, dHeight, Image.SCALE_AREA_AVERAGING);
		
    BufferedImage bimage = new BufferedImage(img.getWidth(null), img.getHeight(null), imageType);
		
    Graphics2D bGr = bimage.createGraphics();
		
    bGr.drawImage(img, 0, 0, null);
		
    bGr.dispose();
		
    return bimage;
		

	}


}