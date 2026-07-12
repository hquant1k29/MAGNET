public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook)  {
	
    try  {
		
        CommentReaderHandler handler = getCommentHandler(workbook);
			
        SAXParserFactory factory = SAXParserFactory.newInstance();
			
        SAXParser saxParser = factory.newSAXParser();
			
        saxParser.parse(in, handler);
			
    
		} catch (Exception e)  {
		
        Logger.getLogger(ClassName.class.getName()).log(Level.SEVERE, null, e);
			
    
		}

	}


}