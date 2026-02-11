class VotacaoAbstrata 
{
    int NumeroSeção;
    int NumeroCandidato;
    

    VotacaoAbstrata ()
    {
    this(0,0);
    }

    VotacaoAbstrata (int secao,
    int candidato)
    {
        NumeroSeção = secao;
        NumeroCandidato = candidato;
    }
}