public class GPTCloneBench  {

 public static BufferedImage scale (BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = null;
		
    if (sbi != null)  {
		
        dbi = new BufferedImage (dWidth, dHeight, imageType);
			
        Graphics2D g = dbi.createGraphics();
			
        g.drawImage(sbi.getScaledInstance((int) (sbi.getWidth() * fWidth), (int) (sbi.getHeight() * fHeight), Image.SCALE_SMOOTH), 0, 0, null);
			
    
		}
    return dbi;
		

	} 


}