public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook) throws ParserConfigurationException, SAXException, IOException  {
	
    CommentHandler handler = getCommentHandler(workbook);
		
    SAXParser saxParser = SAXParserFactory.newInstance().newSAXParser();
		
    saxParser.parse(in, handler);
		

	}


}