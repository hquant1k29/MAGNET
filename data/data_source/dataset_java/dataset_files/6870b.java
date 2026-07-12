public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D gg = (Graphics2D) g;
		
    gg.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    Font fnt = new Font("Helvetica", Font.BOLD, 30);
		
    gg.setFont(fnt);
		
    String text = "Paint Example";
		
    drawRotate(gg, getWidth()/2, getHeight()/2, 90, text);
		

	}


}