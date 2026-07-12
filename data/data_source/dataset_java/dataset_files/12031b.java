public class GPTCloneBench  {

 private XSSFFont transform(HSSFFont fontOld)  {
	
    XSSFFont fontNew = XSSFFont.builder()
            .bold(fontOld.getBoldweight())
            .charSet(fontOld.getCharSet())
            .color(fontOld.getColor())
            .fontName(fontOld.getFontName())
            .fontHeight(fontOld.getFontHeight())
            .italic(fontOld.getItalic())
            .strikeout(fontOld.getStrikeout())
            .typeOffset(fontOld.getTypeOffset())
            .underline(fontOld.getUnderline())
            .build();
		
    return fontNew;
		

	}


}