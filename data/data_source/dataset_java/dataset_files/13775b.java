public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    long duration = System.currentTimeMillis() - startTime;
		
    float progress = duration / (float) RUN_TIME;
		
    linePoint = new Point(getWidth() / 2, Math.round(getHeight() * (progress * 2)));
		    if(progress > 1F)  {
		
        progress = 1F;
			
        ((Timer) e.getSource()).stop();
			
        linePoint = ballPoint = null;
			
    
		}
    else if(progress >= 0.5F)  {
		
        linePoint.y = getHeight() - (linePoint.y - getHeight());
			
        ballPoint.y = linePoint.y;
			
    
		}
    repaint();
		

	}


}