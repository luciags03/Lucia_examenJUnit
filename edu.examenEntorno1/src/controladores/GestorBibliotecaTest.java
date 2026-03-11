package controladores;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GestorBibliotecaTest {

	
	GestorBiblioteca gb= new GestorBiblioteca(300);
	GestorBiblioteca gb0= new GestorBiblioteca(0);
	GestorBiblioteca gbNeg= new GestorBiblioteca(-1);
	GestorBiblioteca gb2= new GestorBiblioteca(10);

	
	
	@Test
	void getStock() {
		assertEquals(300,gb.getStock());
		
	}
	
	@Test
	void prestarLibro() {
		//Si quiere prestar un libro cuando hay stock 0, no se puede (Falso)
		assertFalse(gb0.prestarLibro());
		//Si quiere prestar un libro cuando hay stock negativo, no se puede (Falso)
		assertFalse(gbNeg.prestarLibro());
		//Si quiere prestar un libro cuando el stock es el stock que hay, se puede (True)
		assertTrue(gb.prestarLibro()); 
		//Si quisiera prestar u libro cuando el stock es positivo, tambien se podria (True)
		assertTrue(gb2.prestarLibro());
	}
	@Test
	void devolverLibro() {
		// --SI NO ES SOCIO--
		//Si los dias de retraso son menores a 0 tiene que ponerse en 0 
		assertEquals(0,gb.devolverLibro(-1, false));
		//Si no hay dias de retraso y no es socio, no hay multa
		assertEquals(0,gb.devolverLibro(0, false));
		//Si los dias re retraso fuesen mayores a 0, se incrementa +0,50€
		assertEquals(1*0.50,gb.devolverLibro(1, false));
		//Si los dias de retraso son mayores a 10, se incrementa +0,50€ por dia y luego 5€ por mas de 10 dias
		assertEquals((11*0.50)+5,gb.devolverLibro(11, false));

		// --SI ES SOCIO--
		//Si los dias de retraso son menores a 0 tiene que ponerse en 0 
		assertEquals(0,gb.devolverLibro(-1, true));
		//Si no hay dias de retraso y es socio, no hay multa
		assertEquals(0,gb.devolverLibro(0, true));
		//Si los dias re retraso fuesen mayores a 0, se incrementa +0,50€
		assertEquals(1*0.50*0.90,gb.devolverLibro(1, true));
		//Si los dias de retraso son mayores a 10, se incrementa +0,50€ por dia y luego 5€ por mas de 10 dias, restandole el 10€ del socio
		assertEquals((11*0.50+5)*0.90,gb.devolverLibro(11, true));
	}
	
	@Test
	void devolverLote() {
		
	}

}
