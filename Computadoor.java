package InterfaceAula5_03;

public class Computadoor implements Computador {
	
	@Override
	public void ligar() {
    	System.out.println ("O computador está ligado");
    }
	@Override
	public void reiniciar() {
    	System.out.println ("O computador está sendo reiniciado");
    }
	@Override
	public void desligar() {
    	System.out.println ("O computador está sendo desligado");
    }
	@Override
	public void carregarSistema() {
    	System.out.println ("O computador está carregando Sistema");
    }

}
