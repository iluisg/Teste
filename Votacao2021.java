import java.io.IOException;	
import javax.swing.*;

public class Votacao2021 
{
    public static void main (String args[]) throws IOException
    {
        VotacaoAbstrata [] votacao = new VotacaoAbstrata[200];
        MetodoVotacao m= new MetodoVotacao();
        
       
        int opc=0,op=0;
        
        while(opc!=9)
        {
            opc=Integer.parseInt(JOptionPane.showInputDialog("Estatística de votação:"
                    + "\n 1 - Cadastrar registro com votos "
                    + "\n 2 - Classificar registros "
                    + "\n 3- Gravar dados de votação "
                    + "\n 4 - Menu de Indicadores "
                    + "\n 9- Finaliza"));
            
            switch(opc)
            {
                case 1: votacao= m. FCADRASTRAVOTACAO(votacao);
                    break;
                case 2:votacao=m.FCLASSIFICASECAO(votacao);
                    break;
                case 3:votacao=m.FGRAVAVOTACAO(votacao);
                    break;
                case 4:
                    while(op!=9)
                    {
                            op=Integer.parseInt(JOptionPane.showInputDialog("Menu de Indicadores:"
                                + "\n 1- Quantidade de eleitores por seção"
                                + "\n 2- Número da Seção com maior e menor números de eleitores"
                                + "\n 3- Quantidade de votos por candidato "
                                + "\n 4- Exibir os 10 candidatos mais votados e suas quantidades"));
                        switch(op)
                        {
                            case 1: m.QtdEleitores(votacao);
                                break;
                            case 2:m.MaiorMenor(votacao);
                                break;
                            case 3: m.VotoCandidato(votacao);
                               break;
                            case 4:m.TopDez(votacao);
                                System.exit(0);
                                break;
                              
                        }
                    }
                                
                    break;
                case 9: JOptionPane.showMessageDialog(null,"Programa finalizado.");
                    break;
                default: JOptionPane.showMessageDialog(null, "OPÇÃO INVÁLIDA");               
            }        
        }
    }        
}
