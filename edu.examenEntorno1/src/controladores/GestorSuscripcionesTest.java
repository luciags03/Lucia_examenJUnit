package controladores;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GestorSuscripcionesTest {

	GestorSuscripciones gs = new GestorSuscripciones();
	@Test
	void calcularCosto() {
		//--Si el plan es BASICO--
		
		//Lleva solo 1 mes y no tiene promocion, son 10€
		assertEquals(10,gs.calcularCosto("basico", 1, false));
		//Lleva 8 meses y sin promocion, 10€ del mes por 8 meses
		assertEquals(10*8,gs.calcularCosto("basico", 8, false));
		//LLeva 12 meses y con descuento, 10€ al mes por 12 meses menos el descuento de 0,10€
		assertEquals((120)-(120*0.10),gs.calcularCosto("basico", 12, false));
		//LLeva mas de 12 meses y con descuento, 10€ al mes por 20 meses menos el descuento de 0,10€
		assertEquals((200)-(200*0.10),gs.calcularCosto("basico", 20, false));
		
		//Lleva solo 1 mes y tiene promocion, son 10€, pero si a 10€ le quitas el descuento de 20€ da negativo por lo que le ponemos 0
		assertEquals(0,gs.calcularCosto("basico", 1, true));
		//Lleva 8 meses y con promocion, 10€ del mes por 8 meses - 20 del descuento
		assertEquals((10*8)-20,gs.calcularCosto("basico", 8, true)); 
		//LLeva 12 meses y con promocion, 10€ al mes por 12 meses menos el descuento de 0,10€ y descuento de 20€
		assertEquals((120)-(120*0.10)-20,gs.calcularCosto("basico", 12, true));
		//LLeva mas de 12 meses y con promocion, 10€ al mes por 20 meses menos el descuento de 0,10€ - 20€
		assertEquals((200)-(200*0.10)-20,gs.calcularCosto("basico", 20, true));


		//-- Si el plan es PREMIUM--
		
		//Lleva solo 1 mes y no tiene promocion, son 15€
		assertEquals(15,gs.calcularCosto("premium", 1, false));
		//Lleva 8 meses y sin promocion, 15€ del mes por 8 meses
		assertEquals(15*8,gs.calcularCosto("premium", 8, false));
		//LLeva 12 meses y con descuento, 15€ al mes por 12 meses menos el descuento de 0,10€
		assertEquals((180)-(180*0.10),gs.calcularCosto("premium", 12, false));
		//LLeva mas de 12 meses y con descuento, 15€ al mes por 20 meses menos el descuento de 0,10€
		assertEquals((300)-(300*0.10),gs.calcularCosto("premium", 20, false));
		
		//Lleva solo 1 mes y tiene promocion, son 15€, pero si a 10€ le quitas el descuento de 20€ da negativo por lo que le ponemos 0
		assertEquals(0,gs.calcularCosto("premium", 1, true)); 
		//Lleva 8 meses y con promocion, 15€ del mes por 8 meses - 20 del descuento
		assertEquals((15*8)-20,gs.calcularCosto("premium", 8, true)); 
		//LLeva 12 meses y con promocion, 10€ al mes por 12 meses menos el descuento de 0,10€ y descuento de 20€
		assertEquals((180)-(180*0.10)-20,gs.calcularCosto("premium", 12, true));
		//LLeva mas de 12 meses y con promocion, 10€ al mes por 20 meses menos el descuento de 0,10€ - 20€
		assertEquals((300)-(300*0.10)-20,gs.calcularCosto("premium", 20, true));
	}
	
	@Test
	void puedeVerEstreno() {
		//Si el plan es premium y lleva 1 dia suscrito, puede ver estrenos
		assertTrue(gs.puedeVerEstreno("premium", 1));
		//Si el plan es premium y lleva 0 dias suscrito, no puede ver estrenos
		assertFalse(gs.puedeVerEstreno("premium", 0));
		//Si el plan es basico y lleva 1 dia suscrito, no puede ver estrenos
		assertFalse(gs.puedeVerEstreno("basico", 1));
		//Si el plan es basico y lleva 0 dias suscrito, no puede ver estrenos
		assertFalse(gs.puedeVerEstreno("basico", 0));
		//Si el plan es basico y lleva 30 dias suscrito, puede ver estrenos
		assertTrue(gs.puedeVerEstreno("basico", 30));
		//Si el plan es basico y lleva 35 dias suscrito, puede ver estrenos
		assertTrue(gs.puedeVerEstreno("basico", 35));

	}
	
	@Test
	void cambiarPlan() {
		//Si el usuario tiene deuda no puede cambiarse
		assertFalse(gs.cambiarPlan("basico", "premium", 10));
		//Si el usuario no tiene deuda y va a pasar de plan inferior a superior, puede cambiarse
		assertTrue(gs.cambiarPlan("basico", "premium", 0));
		//Si el usuario no tiene deuda y va a pasar de plan superior a inferior, no puede cambiarse
		assertFalse(gs.cambiarPlan("premium", "basico", 0));
		//Si el usuario no tiene deuda y tiene mismo plan, no puede cambiarse
		assertFalse(gs.cambiarPlan("premium", "premium", 0));
		//Si el usuario no tiene deuda y tiene mismo plan, no puede cambiarse
		assertFalse(gs.cambiarPlan("basico", "basico", 0));
		
	}

}
