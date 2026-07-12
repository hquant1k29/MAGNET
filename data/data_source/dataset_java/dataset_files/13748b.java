public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2d = (Graphics2D) g;
		
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2d.setFont(new Font("Comic Sans MS", Font.BOLD, 18));
		
    g2d.drawString("Distance (mi)", 50, 75);
		

	}


}