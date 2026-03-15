package main;

public class Controller {

	public static void main(String[] args) {		
		ThreadHandler threadHandler = new ThreadHandler(10);
		threadHandler.createThread();		
	}
			
}
