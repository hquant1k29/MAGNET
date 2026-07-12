public class GPTCloneBench  {

 public static BufferedImage scale (BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = null;
		
    if (sbi != null)  {
		
        dbi = new BufferedImage (dWidth, dHeight, imageType);
			
        Graphics2D g = dbi.createGraphics();
			
        g.scale(fWidth, fHeight);
			 
        g.drawImage(sbi, 0, 0, null);
			
        g.dispose();
			
    
		}
    return dbi;
		

	}


}