public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    setRandomXY();
		
    setRandomWH();
		
    checkBounds();
		
    color = new Color ((int)(Math.random() * 0x1000000));
		 // shorter way to generate random colors
    lstShapes.add (new MyCircle (x, y, width, height, color));
		
    repaint ();
		

	}


}