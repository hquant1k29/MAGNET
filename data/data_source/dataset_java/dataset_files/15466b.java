public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    int x = (int) (Math.random () * screenSize.width);
		
    int y = (int) (Math.random () * screenSize.height);
		
    int width = (int) (Math.random () * (screenSize.width / 4));
		
    int height = (int) (Math.random () * (screenSize.height / 4));
		
    limitXYWH();
		
    generateColor();
		
    lstShapes.add (new MyOval (x, y, width, height, color));
		
    repaint ();
		

	}


}