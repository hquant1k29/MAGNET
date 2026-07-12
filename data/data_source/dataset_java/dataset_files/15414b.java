public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
        long duration = System.currentTimeMillis();
		
        float progress = (float) duration / RUN_TIME;
		
        linePoint = new Point(getWidth() / 2, Math.round(getHeight() * (progress < 0.5 ? progress * 2 : 2 - progress * 2)));
		        if (progress > 1f)  {
		
            ((Timer) e.getSource()).stop();
			
            linePoint = ballPoint = null;
			
        
		} else if(progress >= 0.5f)  {
		
            ballPoint.y = linePoint.y;
			
        
		}
        this.repaint();
		

	}


}