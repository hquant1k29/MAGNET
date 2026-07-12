public class GPTCloneBench  {

 @Override
protected void paintComponent(Graphics g)  {
	
    Graphics2D g2 = (Graphics2D) g;
		
    g2.setColor(new Color(255, 200, 0));
		
    g2.fillRect(50, 50, 100, 100);
		
    g2.clearRect(0, 0, 25, 25);
		
    g2.dispose();
		

	}


}