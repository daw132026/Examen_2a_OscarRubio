package examen;

/*
 * La clase fecha, es una clase que contiene distintos métodos y atributos para realizar comprobaciones de fecha.
 * 
 * @author Óscar Rubio Rodríguez
 * @Version 1.0
 */
public class Fecha {
	
	/*
	 * Atributo de la clase, de tipo boleano, que se inicializa para ser utilizado en los próximos métodos.
	 * Nos indica si una fecha es valida o no.
	 */
	public static boolean fechaValida;
	
	/*
	 * Método que se utiliza para verificar si una fecha pasada como párametros es válida.
	 * 
	 * @param anio Introducimos un valor de año en concreto
	 * @param mes Introducimos un valor de mes en concreto
	 * @param dia Introducimos un valor de dia en concreto
	 * 
	 * @return fechaValida Nos devuelve si la fecha en valida o no.
	 */
	public static boolean validarFecha(int anio, int mes, int dia) {
		fechaValida = false;
		if ((dia > 0) && (mes > 0) && (anio > 0)) {
			if ((mes <= 12) && (dia <= 31)) {
				if (mes == 2) {
					fechaValida = dia <= 28;
				} else if (mes % 2 == 0) {
					fechaValida = dia <= 30;
				} else {
					fechaValida = dia <= 31;
				}
			}
		}
		return fechaValida;
	}
}