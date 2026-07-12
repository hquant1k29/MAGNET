public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    long duration = System.currentTimeMillis() - startTime;
		
    float progress = duration / (float) RUN_TIME;
		
    linePoint = new Point();
		
    linePoint.x = getWidth() / 2;
		    if (progress > 1f)  {
		
        progress = 1f;
			
        ((Timer) e.getSource()).stop();
			
        linePoint = ballPoint = null;
			
    
		}
    else  {
		
        linePoint.y = Math.round(getHeight() * progress * 2);
			
        if (progress > 0.5f)
            linePoint.y = getHeight() - (linePoint.y - getHeight());
			
        if (progress > 0.5f)
            ballPoint.y = linePoint.y;
			
    
		}
    repaint();
		

	}


}