package es.upm.dit.repaso.PatiodeJuegos;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URL;

public class Ejercicio {
	URL unaPagina = new URL("http://web.dit.upm.es/index.html");
	fichBytes = unaPagina.openStream();
	InputStreamReader reader1 = new InputStreamReader(fichBytes);
	BufferedReader buf = new BufferedReader(reader1);
	String textoOriginal = "", linea;
	while (liea=buf.readLine()!= null) {
		textoOriginal += linea;
		String textoModificado = textoOriginal.replace("<h2></h2>", "<h2>Hola</h2>");
	}
	salidaBytes = new FileOutputStream("doc1.html");
	PrintWriter writer = new PrintWriter(salidaBytes);
	writer.print(textoModificado);
	
	
	
	
}
