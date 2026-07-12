public class GPTCloneBench  {

public void mouseDragged (MouseEvent event)  {
	
    Component vport = event.getSource;
		
    Component label = vport.getView;
		
    Point currentPoint = event.getPoint;
		
    Point viewPoint = vport.getViewPosition;
		
    viewPoint.translate (pp.x - currentPoint.x, pp.y - currentPoint.y);
		
    label.scrollRectToVisible (new Rectangle (viewPoint, vport.getSize));
		
    pp.setLocation (currentPoint);
		

	}


}