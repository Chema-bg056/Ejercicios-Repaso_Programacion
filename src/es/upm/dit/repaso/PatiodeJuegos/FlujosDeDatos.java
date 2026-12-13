package es.upm.dit.repaso.PatiodeJuegos;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;

public class FlujosDeDatos {
	
	InputStream entrada = null;
	OutputStream salida = null;
	try {
		URL unaPagina = new URL("http://web.dit.upm.es/~social/ditupm.gif");
		entrada = unaPagina.openStream();
		salida = new FileOutputStream("doc1.gif");
		//int b = entrada.read();
		int b; byte buf[] = new byte[4096];
		
		while((b=entrada.read(buf))!=-1) {
			salida.write(buf, 0, b);
			b = entrada.read();
		}
		salida.flush();
	
	}
	catch(Exception e){ }
		finally { if (entrada == null) entrada.close();
	if (salida == null) salida.close();
	}
	}
	}

