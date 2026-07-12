public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook)  {
	
    DefaultHandler handler = null;
		
    try  {
		
        handler = getCommentHandler(workbook);
			
        SAXParser saxParser = getSAXParser();
			
        saxParser.parse(in, handler);
			
    
		} catch (Exception e)  {
		
        e.printStackTrace();
			
    
		}

	}


}