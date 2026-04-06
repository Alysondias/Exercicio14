import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
    int n1, n2, soma;
    
    n1 = Integer.parseInt(JOptionPane.showInputDialog(" Digite o primeiro numero: "));
    n2 = Integer.parseInt(JOptionPane.showInputDialog(" Digite o segundo numero: "));
    
    soma = n1 + n2;
    
    if (soma > 10){
        JOptionPane.showMessageDialog(null," Resultado é "+ soma);
    }
    }
}
