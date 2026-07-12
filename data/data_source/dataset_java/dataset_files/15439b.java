public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setFont(new Font("Verdana", Font.PLAIN, 15));
		
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2.drawString("Distance (cm)", 50, 50);
		

	}


}