public class GPTCloneBench  {

 public static BufferedImage scale (BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = null;
		
    if (sbi != null)  {
		
        dbi = new BufferedImage (dWidth, dHeight, imageType);
			
        RescaleOp rescaleOp = new RescaleOp((float) fWidth, (float) fHeight, null);
			
        rescaleOp.filter(sbi, dbi);
			
    
		}
    return dbi;
		

	}


}