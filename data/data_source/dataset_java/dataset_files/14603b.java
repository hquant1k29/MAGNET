public class GPTCloneBench  {

public void paintComponent (Graphics g)  {
	
    super.paintComponent (g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 25));
		
    String text = "Java Coding!";
		
    int textWidth = g.getFontMetrics().stringWidth(text);
		
    drawRotate(g2, getWidth(), getHeight()/2, 45, text);
		

	}


}