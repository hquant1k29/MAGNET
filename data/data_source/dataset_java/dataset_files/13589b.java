public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setFont(new Font("Georgia", Font.PLAIN, 15));
		
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2.drawString("Distance (km)", 70, 70);
		

	}


}