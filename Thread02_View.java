package view;

import java.util.concurrent.Semaphore;
import controller.Thread02;


public class Thread02_View {

	public static void main(String[] args) {
		
		Semaphore semaforo = new Semaphore(2);
		Semaphore pistaNorte = new Semaphore(1);
		Semaphore pistaSul = new Semaphore(1);
		
		for (int aviao = 1; aviao <= 12; aviao++) {
			Thread02 t = new Thread02(aviao, semaforo, pistaNorte, pistaSul);
			t.start();
		}
	}
}