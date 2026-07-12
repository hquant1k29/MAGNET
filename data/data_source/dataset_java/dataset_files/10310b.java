public class GPTCloneBench  {

private void parseComments(InputStream in, Workbook workbook) throws IOException, SAXException, ParserConfigurationException  {
	
    SAXParser parser = SAXParserFactory.newInstance().newSAXParser();
		
    CommentHandler handler = getCommentHandler(workbook);
		
    parser.parse(in, handler);
		

	}


}