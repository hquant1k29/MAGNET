public class GPTCloneBench  {

private void parseComments (InputStream in, Document workbook)  {
	
    try  {
		
        DefaultHandler handler = getCommentHandler (workbook);
			
        SAXParser saxParser = getSAXParser ();
			
        saxParser.parse (in, handler);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace ();
			
    
		}

	}


}