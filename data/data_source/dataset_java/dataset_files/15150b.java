public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    Font myFont = new Font ("Courier New", 1, 50);
		
    g2.setFont(myFont);
		
    String str = "Graphics!";
		
    drawRotate(g2, getWidth()/2, getHeight()/2, 180, str);
		

	}


}