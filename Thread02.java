package controller;

import java.util.concurrent.Semaphore;

public class Thread02 extends Thread{
	
	private String nomePista;
	private int aviao;
	private int pista;
	private int limInicial;
	private int limFinal;
	private Semaphore semaforo;
	private Semaphore pistaNorte;
	private Semaphore pistaSul;

	public Thread02(int aviao, Semaphore semaforo, Semaphore pistaNorte, Semaphore pistaSul) {
		this.aviao = aviao;
		this.semaforo = semaforo;
		this.pistaNorte = pistaNorte;
		this.pistaSul = pistaSul;
	}
	
	public void run() {
		Viajar();
	}
	
	public void Viajar() {
		System.out.println("Aviao " +aviao+ " comecou a manobrar");
		Manobra();
		System.out.println("Aviao " +aviao+ " terminou de manobrar");
		System.out.println("Aviao " +aviao+ " comecou a taxiar");
		Taxiar();
		System.out.println("Aviao " +aviao+ " terminou de taxiar");

		try {
			semaforo.acquire();
			Decolagem();
			Afastamento();
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			semaforo.release();
		}
	}
	
	public void Manobra() {
		limInicial = 300;
		limFinal = 700;
		Sleep(limInicial, limFinal);
	}
	
	public void Taxiar() {
		limInicial = 500;
		limFinal = 1000;
		Sleep(limInicial, limFinal);
	}
	
	public void Decolagem() throws InterruptedException {
		pista = (int) (Math.random() * 2) + 1;
		
		if (pista == 1) {
			pistaNorte.acquire();
			try {
				nomePista = "norte";
				System.out.println("Aviao " +aviao+ " comecou a DECOLAR na pista " +nomePista);
				limInicial = 600;
				limFinal = 800;
				Sleep(limInicial, limFinal);
				System.out.println("Aviao " +aviao+ " terminou de DECOLAR na pista " +nomePista);
			} finally {
				pistaNorte.release();
			}
		} else {
			pistaSul.acquire();
			try {
				nomePista = "sul";
				System.out.println("Aviao " +aviao+ " comecou a DECOLAR na pista " +nomePista);
				limInicial = 600;
				limFinal = 800;
				Sleep(limInicial, limFinal);
				System.out.println("Aviao " +aviao+ " terminou de DECOLAR na pista " +nomePista);
			} finally {
				pistaSul.release();
			}
		}
	}
	
	public void Afastamento() {
		System.out.println("Aviao " +aviao+ " comecou o afastamento");
		limInicial = 300;
		limFinal = 800;
		Sleep(limInicial, limFinal);
		System.out.println("Aviao " +aviao+ " terminou o afastamento");
	}
	
	public void Sleep(int limInicial, int limFinal) {
		int tempo = (int) (Math.random() * (limFinal - limInicial + 1)) + limInicial;
		try {
			sleep (tempo);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}