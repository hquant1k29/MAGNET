public class GPTCloneBench  {

public ResponseEntity<?> match(@PathVariable String matchId, @RequestBody String body, HttpServletRequest request, HttpServletResponse response)  {
	
    Optional<Product> p = service.getProduct(request.getProductId());
		
    if(p.isPresent())  {
		
        return new ResponseEntity<>(p.get(), HttpStatus.FOUND);
			
    
		}
    return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		

	}


}