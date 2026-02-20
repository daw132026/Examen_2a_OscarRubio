package examen;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class FechaTest {

	Fecha f = new Fecha();
	
	@Test
	void CP1() {
		boolean ResultadoEsperado = f.validarFecha(1, 1, 0);
		assertFalse(ResultadoEsperado);
	}
	
	@Test
	void CP2() {
		boolean ResultadoEsperado = f.validarFecha(1, 0, 1);
		assertFalse(ResultadoEsperado);
	}
	
	@Test
	void CP3() {
		boolean ResultadoEsperado = f.validarFecha(0, 1, 1);
		assertFalse(ResultadoEsperado);
	}
	
	@Test
	void CP4() {
		boolean ResultadoEsperado = f.validarFecha(1, 14, 1);
		assertFalse(ResultadoEsperado);
	}
	
	@Test
	void CP5() {
		boolean ResultadoEsperado = f.validarFecha(1, 11, 32);
		assertFalse(ResultadoEsperado);
	}

}
