
import javax.swing.JOptionPane;
  

    public class Exercicio_25_vetor {

        public static void main(String[] args) {

            double media;
            int soma = 0;
            int numeros[] = new int[20];

            for (int i = 0; i < 20; i++) {

                numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite um numero"));

                soma = soma + numeros[i];
            }
            System.out.println("Soma: " + soma);

            media = soma / 20;
            System.out.println("Media: " + media);
            
            for (int i = 0; i < 20; i++){
                for (int j = i + 1; j < 20; j++){
                        
                    if (numeros[i] > numeros [j]){
                        
                        int temp = numeros[i];
                        numeros[i] = numeros[j];
                        numeros[j] = temp;
                    }
                }
            }
              System.out.println("Numeros ordenados:");
        for (int i = 0; i < 20; i++) {
            System.out.println(numeros[i]);
                }
              }
        }
