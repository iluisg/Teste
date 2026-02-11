import java.io.*;
import javax.swing.*;
import java.util.Random;

public class MetodoVotacao 
{
    public VotacaoAbstrata[] FCADRASTRAVOTACAO(VotacaoAbstrata[]votacao) throws IOException
    {
       
        int i,secao,candidato; 
        String fileName="Votação2021.txt";
        
        
        for (i=0;i<200;i++)
        {
            votacao[i]= new VotacaoAbstrata();
        }
        
        Random rand = new Random();
        for (i=0;i<200;i++)
        {
           secao=rand.nextInt(10)+1;
           candidato=rand.nextInt(300)+1;
           votacao[i]= new VotacaoAbstrata(secao,candidato);
        }
        System.out.println("Cadastro finalizado!");
       
        return votacao;
    }
    
   public VotacaoAbstrata[] FCLASSIFICASECAO(VotacaoAbstrata[]votacao) throws IOException
    {
        int i,j;
        String fileName="Votação2021.txt";
        
        for (i=0;i<200;i++)
        {
            for (j=0;j<199-i;j++)
            {
                if (votacao[j].NumeroSeção>votacao[j+1].NumeroSeção)
                {
                    VotacaoAbstrata temp = votacao[j];
                    votacao[j] = votacao[j+1];
                    votacao[j+1] = temp;
                }
            }
        }
        System.out.println("Dados classificados!");
        return votacao;
    }
   
   public VotacaoAbstrata[] FGRAVAVOTACAO(VotacaoAbstrata[]votacao) throws IOException 
   {
       int i;
       String fileName="Votação2021.txt";
       BufferedWriter gravar = new BufferedWriter(new FileWriter(fileName));
   
       
       for(i=0;i<200;i++)
       {
           gravar.write(Integer.toString(votacao[i].NumeroSeção));
           gravar.newLine();
           
           gravar.write(Integer.toString(votacao[i].NumeroCandidato));
           gravar.newLine();
       }
       
       System.out.println("Arquivo gerado.\n");
       
       
       gravar.close();
       return votacao;
   }
   
   
   public void QtdEleitores(VotacaoAbstrata[]votacao) throws IOException
   {
       int[] contagem = new int[11];
       int i;
       
       for (i=0;i<200;i++)
       {
           contagem[votacao[i].NumeroSeção]=contagem[votacao[i].NumeroSeção]+1;
       }
       
       for (i=1;i<11;i++)
       {
           System.out.println("Secao " + i + ": " + contagem[i] + " voto(s)");
       }
   }
   
   public void MaiorMenor(VotacaoAbstrata[]votacao) throws IOException
   {
       int [] contagem = new int[11];
       int i, secmax=0, secmin=0, maior=0,menor=0;
       
       for (i=0;i<200;i++)
       {
           contagem[votacao[i].NumeroSeção]=contagem[votacao[i].NumeroSeção]+1;
       }
       
       for (i=1;i<11;i++)
       {
           if (i==1)
           {
               maior = contagem[i];
               menor = contagem[i];
               
           }
           
           else if (contagem[i]>maior)
           {
               maior = contagem[i];
               secmax=i;
               
           }
           else if (contagem[i]<menor)
           {
               menor=contagem[i];
               secmin=i;
           }
       }
       System.out.println("\n A secao " + secmax + " teve a maior quantidade de eleitores: " + maior + " eleitores.");
       System.out.println("A secao " + secmin + " teve a menor quantidade de eleitores: " + menor + " eleitores.");
   }
   
   public void VotoCandidato(VotacaoAbstrata[]votacao)throws IOException
   {
       int[]voto=new int[301];
       int i;
       int candidato [][] = new int [301][2];
       
       for(i=0;i<200;i++)
       {
           voto[votacao[i].NumeroCandidato]=voto[votacao[i].NumeroCandidato]+1;
       }
       
        for(i=0;i<200;i++)
        {
            if(voto[i]>0)
            {
                System.out.println("O candidato " + i + " obteve " + voto[i] + " votos.");
            }
        } 
   }
   
   public void TopDez(VotacaoAbstrata[]votacao)throws IOException
   {
       int[]contagem=new int[301]; //vetor para armazenar a quantidade de votos
       int [][]ranking = new int[301][2]; //matriz coluna 0 qualifica os candidatos, coluna 1 quantifica os votos 
       int i,j,topdez=0;
       int[]aux; //auxiliar para armazenar a linha completa
       
       //contagem de votos
       for(i=0;i<200;i++)
       {
           contagem[votacao[i].NumeroCandidato]=contagem[votacao[i].NumeroCandidato]+1;
       }
       
       for (i=1;i<301;i++)
       {
           ranking[i][0]=i; //numero do candidato
           ranking[i][1]=contagem[i]; //contagem de votos por candidato
       }
       
       for (i=1; i<301;i++)
       {
           for (j=1;j<301-i;j++)
           {
               if (ranking[j][1]<ranking[j+1][1]) //ordenar decrescente os candidatos pelo numero de votos ranking[j][1]
               {
                 aux=ranking[j];
                 ranking[j]=ranking[j+1];
                 ranking[j+1]=aux;
               }
           }
       }
       System.out.println("\nOs 10 candidatos mais votados sao:");
       
       for (i=1;i<301 && topdez<10;i++)
       {
           if (ranking[i][1]>0)
           {
               System.out.println("Candidato " + ranking[i][0] + ": " + ranking[i][1] + " votos.");
               topdez=topdez+1;
           }
       }
       
       
   }
}
