public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Product p = service.getProduct(request.getParameter("productId"));
		
    if(p == null)  {
		
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
			
    
		}
    return new ResponseEntity<>(p, HttpStatus.OK);
		

	}


}