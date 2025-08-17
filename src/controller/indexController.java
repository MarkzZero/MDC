package controller;

public class indexController {

	public indexController() {
		super();
	}
	
	public int recursiva(int x, int y) {
	    if (x == y) {
	        return x; 
	    } else if (x > y) {
	        return recursiva(x - y, y); 
	    } else {
	        return recursiva(y, x); 
	    }
	}

}
