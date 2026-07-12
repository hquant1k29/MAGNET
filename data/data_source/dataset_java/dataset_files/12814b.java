public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2d = (Graphics2D) g;
		
    g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		
    g2d.setFont(new Font("Comic Sans MS", Font.BOLD, 30));
		
    String text = "Welcome!";
		
    int textWidth = g.getFontMetrics().stringWidth(text);
		
    int textHeight = g.getFontMetrics().getHeight();
		
    drawRotate(g2d, getWidth()/2, getHeight()/2, 315, text);
		

	}


}