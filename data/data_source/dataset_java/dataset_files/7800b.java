public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook)  {
	
    try  {
		
        SAXParser saxParser = getSAXParser();
			
        CommentHandler handler = getCommentHandler(workbook);
			
        saxParser.parse(in, handler);
			
    
		} catch (Exception e)  {
		
        Logger.getGlobal().log(Level.SEVERE, "Error parsing comments", e);
			
    
		}

	}


}