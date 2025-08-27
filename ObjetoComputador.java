package InterfaceAula5_03;

public class ObjetoComputador {

	public static void main(String[] args) {
		Computadoor objetoGamer01 = new Computadoor();
		Computadoor objetoGamer02 = new Computadoor();
		Computadoor objetoGamer03 = new Computadoor();
		
		Computadoor objetoHome01 = new Computadoor();
		Computadoor objetoHome02 = new Computadoor();
		Computadoor objetoHome03 = new Computadoor();
		
		//gamer
		System.out.println("--O Computador Gamer está:--");
		objetoGamer01.carregarSistema();
		objetoGamer02.desligar();
		objetoGamer03.ligar();
		objetoGamer02.reiniciar();
		
		
		//home
		System.out.println("--O Computador Home está:--");
		objetoHome02.carregarSistema();
		objetoHome03.desligar();
		objetoHome01.ligar();
		objetoHome01.reiniciar();
		

	}

}
