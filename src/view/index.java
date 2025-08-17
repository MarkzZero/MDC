package view;
import javax.swing.JOptionPane;

import controller.indexController;
public class index {

	public static void main(String[] args) {
		indexController index = new indexController();
		int a = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro valor: "));
		int b = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo valor: "));
		
		while(a < 1) {
			a = Integer.parseInt(JOptionPane.showInputDialog("Insira o primeiro valor: "));
		}
		
		while(b < 1) {
			b = Integer.parseInt(JOptionPane.showInputDialog("Insira o segundo valor: "));
		}
		
		int r = index.recursiva(a, b);
		
		System.out.println("O MDC entre "+ a +" e "+ b +" é: "+ r);
	}

}
