package es.upm.dit.repaso.PatiodeJuegos;
import java.util.concurrent.*;
import java.io.FileInputStream;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class PatioDeJuegos implements Callable<Integer> {
	
	private int[] arr;
	public PatioDeJuegos(int[] arr) {
		this.arr = arr;
	}

	@Override
	public Integer call() throws Exception {
		int suma = 0;
		for(int i:arr) {
			suma+=arr[i];
		}
		return suma;
	}
	}
	
	
	
	
