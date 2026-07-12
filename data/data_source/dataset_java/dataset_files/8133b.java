public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport vp = (JViewport) e.getSource();
		
    JComponent comp = (JComponent) vp.getView();
		
    Point mouseCoordinate = e.getPoint();
		
    Point viewPosition = vp.getViewPosition();
		
    int xDifference = mouseCoordinate.x - pp.x;
		
    int yDifference = mouseCoordinate.y - pp.y;
		
    viewPosition.translate(xDifference, yDifference);
		
    comp.scrollRectToVisible(new Rectangle(viewPosition, vp.getSize()));
		
    pp.setLocation(mouseCoordinate);
		

	}


}