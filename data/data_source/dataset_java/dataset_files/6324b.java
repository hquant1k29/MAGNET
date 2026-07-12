public class GPTCloneBench  {

 public static BufferedImage scale (BufferedImage sbi, int imageType, int dWidth, int dHeight, double fWidth, double fHeight)  {
	
    BufferedImage dbi = null;
		
    if (sbi != null)  {
		
        dbi = new BufferedImage(dWidth, dHeight, imageType);
			
        AffineTransform at = new AffineTransform();
			
        at.scale(fWidth, fHeight);
			
        AffineTransformOp scaleOp = new AffineTransformOp(at, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			
        dbi = scaleOp.filter(sbi, null);
			
        return dbi;
			
    
		}
    else  {
		
        return null;
			
    
		}

	}


}