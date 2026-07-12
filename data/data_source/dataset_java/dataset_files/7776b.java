public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setBackground(new Color(0, 0, 0, 0));
		
    g2.setColor(Color.cyan);
		
    g2.fillRect(0, 0, 200, 200);
		
    g2.clearRect(100, 100, 100, 100);
		
    g2.dispose();
		

	}


}