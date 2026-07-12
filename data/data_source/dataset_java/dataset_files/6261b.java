public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook)  {
	
    try  {
		
        CommentsHandler handler = getCommentHandler(workbook);
			
        SAXParserFactory factory = SAXParserFactory.newInstance();
			
        SAXParser saxParser = factory.newSAXParser();
			
        saxParser.parse(in, handler);
			
    
		} catch (ParserConfigurationException | SAXException | IOException e)  {
		
        e.printStackTrace();
			
    
		}

	}


}