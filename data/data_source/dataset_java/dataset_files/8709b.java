public class GPTCloneBench  {

public ResponseEntity match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p = null;
		
    try  {
		
        p = service.findById(request.getProductId());
			
    
		} catch (Exception e)  {
		
        return new ResponseEntity(HttpStatus.NOT_FOUND);
			
    
		}
    return new ResponseEntity(p, HttpStatus.OK);
		

	}


}