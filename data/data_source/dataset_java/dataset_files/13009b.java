public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2d = (Graphics2D) g;
		
    RenderingHints rh = new RenderingHints(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2d.setRenderingHints(rh);
		
    g2d.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
		
    g2d.drawString("Distance (km)", 10, 30);
		

	}


}