public class GPTCloneBench  {

private HSSFFont transform(HSSFWorkbook workbook, XSSFFont font)  {
	
    HSSFFont newFont = workbook.createFont();
		
    Arrays.asList(font.getClass().getMethods())
            .forEach(method ->  {
		
                try  {
			
                    Method newFontMethod = newFont.getClass().getMethod(method.getName(), method.getParameterTypes());
				
                    newFontMethod.invoke(newFont, method.invoke(font));
				
                
			} catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e)  {
			
                    e.printStackTrace();
				
                
			}
            
		});
		
    return newFont;
		

	}


}