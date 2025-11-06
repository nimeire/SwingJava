package br.edu.usuario.view;
import javax.swing.SwingUtilities;
import br.edu.usuario.model.PreferenciasUsuario;
public class Main {

	public static void main(String[] args) {
		  SwingUtilities.invokeLater(() -> {
	            new PreferenciasUsuario();
	        });
	}

}
