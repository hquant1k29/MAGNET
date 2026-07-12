public class GPTCloneBench  {

public void paintComponent(Graphics g)  {
	
    super.paintComponent(g);
		
    Graphics2D g2 = (Graphics2D) g;
		
    Font myFont = new Font("Courier New", Font.ITALIC, 10);
		
    g2.setFont(myFont);
		
    g2.drawString("Distance (yard)", getWidth() - 100, getHeight() - 50);
		

	}


}