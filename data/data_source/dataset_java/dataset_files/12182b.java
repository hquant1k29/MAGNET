public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook) throws Exception  {
	
    CommentParserHandler handler = getCommentHandler(workbook);
		
    SAXParserFactory factory = SAXParserFactory.newInstance();
		
    SAXParser saxParser = factory.newSAXParser();
		
    saxParser.parse(in, handler);
		

	}


}