public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport viewPoint = (JViewport) e.getSource();
		
    JComponent compnt = (JComponent) viewPoint.getView();
		
    Point mouseP = e.getPoint();
		
    Point viewPos = viewPoint.getViewPosition();
		
    int xDist = mouseP.x - pp.x;
		
    int yDist = mouseP.y - pp.y;
		
    viewPos.translate(xDist, yDist);
		
    compnt.scrollRectToVisible(new Rectangle(viewPos, viewPoint.getSize()));
		
    pp.setLocation(mouseP);
		

	}


}