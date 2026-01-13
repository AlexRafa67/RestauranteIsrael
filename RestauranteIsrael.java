package RestauranteIsrael;

/**
 * La clase RestauranteIsrael gestiona stock y comensales del restaurante Israel
 * 
 * @author Alexandru Rafa
 * @version 1.0
 * 
 */
public class RestauranteIsrael {
	/**
	 * Contiene la información sobre el horario del restaurante Israel.
	 */
	public String horario;
	private int patatas;
	private int calamares;
	private static RestauranteIsrael miRestaurante;

	/**
	 * Constructor para el restaurante Israel
	 * 
	 * @param a Representa el número de patatas en stock
	 * @param b Representa el número de calamares en stock
	 */
	public RestauranteIsrael(int a, int b) {
		this.setPatatas(a);
		this.setCalamares(b);
	}

	/**
	 * Método que calcula el número de raciones en función del stock de patatas
	 * existentes
	 * 
	 * @return Devuelve la cantidad de raciones disponibles
	 */
	int cantP() {
		int a = this.getPatatas() * 3;
		return a;
	}

	/**
	 * Método que calcula el número de raciones en función del stock de calamares
	 * existentes
	 * 
	 * @return Devuelve la cantidad de raciones disponibles
	 */
	int cantC() {
		int ch = this.getCalamares() * 6;
		return ch;
	}

	/**
	 * Método para añadir calamares al stock de calamares
	 * 
	 * @param c Cantidad calamares para añadir al stock
	 */
	public void addCalamares(int c) {
		this.setCalamares(this.getCalamares() + c);
	}

	/**
	 * Método para añadir patatas al stock de patatas
	 * 
	 * @param d Cantidad patatas para añadir al stock
	 */
	public void addPatatas(int d) {
		this.setPatatas(this.getPatatas() + d);
	}

	/**
	 * @hidden
	 */
	public static void main(String[] args) {
		miRestaurante = new RestauranteIsrael(50, 60);
		System.out.println("Cantidad de calamares: " + miRestaurante.getCalamares());
		System.out.println("Cantidad de patatas: " + miRestaurante.getPatatas());
		calculaComensales(miRestaurante);
		miRestaurante.addCalamares(1);
		miRestaurante.addPatatas(80);
		System.out.println("\nPedido Recibido!! Stock actual: ");
		System.out.println(miRestaurante.getPatatas() + " patatas.\n" + miRestaurante.getCalamares() + " calamares");
		calculaComensales(miRestaurante);
	}

	/**
	 * Método con el que se calcula el número de comensales en función del número de
	 * raciones, mostrando por pantalla el resultado
	 * 
	 * @param r1 El restaurante del que se desea saber la información de comensales
	 */
	public static void calculaComensales(RestauranteIsrael r1) {
		if (r1.cantP() <= r1.cantC()) {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantP() + " personas con raciones de patatas máximo");
		} else {
			System.out.println(
					"\nIsrael puede dar de comer a " + r1.cantC() + " personas con raciones de calamares máximo");
		}
	}

	/**
	 * Método para obtener el número de calamares en stock
	 * 
	 * @return Devuelve el número de calamares en stock
	 */
	public int getCalamares() {
		return calamares;
	}

	/**
	 * Método para establecer la cantidad de calamares que hay en stock
	 * 
	 * @param calamares Establece la cantidad de calamares
	 */
	public void setCalamares(int calamares) {
		this.calamares = calamares;
	}

	/**
	 * Método para obtener el número de patatas en stock
	 * 
	 * @return Devuelve el número de patatas en stock
	 */
	public int getPatatas() {
		return patatas;
	}

	/**
	 * Método para establecer la cantidad de patatas que hay en stock
	 * 
	 * @param patatas Establece la cantidad de patatas
	 */
	public void setPatatas(int patatas) {
		this.patatas = patatas;
	}
}
