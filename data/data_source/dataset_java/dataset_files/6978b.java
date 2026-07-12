public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long duration = System.currentTimeMillis();
		
    float progress = (float) duration / (float) RUN_TIME;
		
    linePoint = new Point();
		
    int halfWidth = getWidth() / 2;
		    if (progress < 0.5f)
        linePoint.setLocation(halfWidth, getHeight() * (progress * 2));
		
    else if (progress >= 1f)  {
		
        progress = 1f;
			
        ((Timer) e.getSource()).stop();
			
        linePoint = null;
			
        ballPoint = null;
			
    
		}
    else  {
		
        int height = getHeight();
			
        linePoint.setLocation(halfWidth, height-(height*progress*2 - height));
			
        ballPoint.y = linePoint.y;
			
    
		}
    repaint();
		

	}


}