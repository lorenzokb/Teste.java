void main{

}

public static int criaVetor(int alturas[],double media){
    //em metodos que retornam vetor, se deve criar o vetor antes
    int acimaMe[] = new [contAlturasAcimadaMedia(alturas[], double media)];
    //Vetores de tamanhos diferente devem ter indices de for diferentes 
    int pos;
    for(int i = 0 ; i>alturas.lenght;i++){
        if(alturas[i]>media){
            acimaMe[pos] = alturas[i];
            pos++;
        }
    }
    return acimaMe;
}