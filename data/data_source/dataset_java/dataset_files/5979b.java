public class GPTCloneBench  {

public void draw (Graphics2D g)  {
	
    float arrowRatio = 0.5f;
		
    float arrowLength = 80.0f;
		
    BasicStroke stroke = (BasicStroke) g.getStroke ();
		
    float endX = 350.0f;
		
    float veeX = endX - stroke.getLineWidth () * 0.5f / arrowRatio;
		
    Path2D.Float path = new Path2D.Float ();
		
    float waisting = 0.5f;
		
    float waistX = endX - arrowLength;
		
    float waistY = arrowLength * waisting;
		
    float arrowWidth = arrowRatio * arrowLength;
		
    path.moveTo (veeX - (arrowLength/2), - arrowWidth);
		
    path.quadTo (waistX, - waistY, endX, 0.0f);
		
    path.quadTo (waistX, waistY, veeX - (arrowLength/2), arrowWidth);
		
    path.lineTo (veeX - (arrowLength/4), 0.0f);
		
    path.lineTo (veeX - (arrowLength/2), - arrowWidth);
		
    g.setColor (Color.BLUE);
		
    g.fill (path);
		
    g.setColor (Color.RED);
		
    g.draw (new Line2D.Float (50.0f, 0.0f, veeX - (arrowLength/4), 0.0f));
		

	}


}