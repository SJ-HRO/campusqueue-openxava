package com.udla.campusqueue.run;

import org.openxava.util.*;

/**
 * Ejecuta esta clase para arrancar la aplicación.
 */

public class campusqueue {

	public static void main(String[] args) throws Exception {
		DBServer.start("campusqueue-db"); // Para usar tu propia base de datos comenta esta línea y configura src/main/webapp/META-INF/context.xml
		AppServer.run("campusqueue"); // Usa AppServer.run("") para funcionar en el contexto raíz
	}

}
