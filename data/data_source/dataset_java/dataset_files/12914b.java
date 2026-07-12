public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2d = (Graphics2D) g;
		
    g2d.setFont(new Font("Courier", Font.BOLD, 25));
		
    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
    g2d.drawString("Distance (inch)", 80, 80);
		

	}


}