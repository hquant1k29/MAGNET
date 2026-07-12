public class GPTCloneBench  {

 public void mouseDragged (MouseEvent e)  {
	
    JViewport vp = (JViewport) e.getSource();
		
    JComponent comp = (JComponent) vp.getView();
		
    Point mousePoint = e.getPoint();
		
    Point viewportPosition = vp.getViewPosition();
		
    int xOffset = mousePoint.x - pp.x;
		
    int yOffset = mousePoint.y - pp.y;
		
    viewportPosition.translate(xOffset, yOffset);
		
    comp.scrollRectToVisible(new Rectangle(viewportPosition, vp.getSize()));
		
    pp.setLocation(mousePoint);
		

	}


}