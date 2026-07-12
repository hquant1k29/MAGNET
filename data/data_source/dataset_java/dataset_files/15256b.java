public class GPTCloneBench  {

public void paintComponent (Graphics g)  {
	
    super.paintComponent (g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setRenderingHint(RenderingHints.KEY_TEXT_LCD_CONTRAST,100);
		
    g2.setFont(new Font("TimesRoman", Font.PLAIN, 48));
		
    String text = "Hello Java!";
		
    int textWidth = g.getFontMetrics().stringWidth(text);
		
    drawRotate(g2, getWidth()/2, getHeight()/2, 180, text);
		

	}


}