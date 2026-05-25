 class Biblioteca {
     //Lorenzo Kovalski 25201299

        //Metodo que calcula a area de um circulo
        public static double areaCirculo (double raio){
            double areadocirculo = (raio * raio * Math.PI);
            return areadocirculo;
        }

        //metodo que calcula a area do retangulo e quadrado
        public static double areaQuadradoRetangulo (double base, double altura){
            double AreaQR = (base * altura);
            return AreaQR;
        }

        //metodo que calculo area do triangulo
        public static double areaTriangulo (double base, double altura){
            double AreaTri = (base * altura / 2);
            return AreaTri;
        }

        //PERIMETROS

        //metodo que calcula o perimetro do circulo
        public static double perimetroCirculo (double raio){
            double perimetroCir = (2 * Math.PI * raio);
            return perimetroCir;
        }

        //metodo que calculo o perimetro do quadrado
        public static double perimetroQuadrado (double lado){
            double perimetroQua = (4 * lado);
            return perimetroQua;
        }

        //metodo que calcula o perimetro do retangulo
        public static double perimetroRetangulo (double base, double altura){
            double perimetroRet = (2 * base + 2 * altura);
            return perimetroRet;
        }

        //metodo que calculo perimetro do triangulo
        public static double perimetroTriangulo (double lado1, double lado2, double
                lado3){
            double perimetroTri = (lado1 + lado2 + lado3);
            return perimetroTri;
        }

        //VOLUMES

        //metodo que calcula volume de esferas
        public static double volumeEsfera (double raio){
            double volumeEsf = (4.0 / 3.0) * Math.PI * Math.pow(raio,3);
            return volumeEsf;
        }

        //metodo que calcula o volume de um cilindro
        public static double volumeCilindro (double altura, double raio){
            double volumeCil = (altura * Math.PI * Math.pow(raio,2));
            return volumeCil;
        }

        //metodo que calcula o volume de um cubo
        public static double volumeCubo (double aresta){
            double volumeCub = (Math.pow(aresta,3));
            return volumeCub;
        }

        //metodo if e else
        public static boolean ParImpar ( int valor){
            if(valor % 2 ==0){
                System.out.println("par");
                return true;
            }else{
                System.out.println("impar");
                return false;
            }
        }

        public static boolean multiplo ( int valor1, int valor2){
            if(valor1 % valor2 == 0){
                System.out.println("multiplo");
                return true;
            }else{
                System.out.println("Não é multiplo");
                return false;
            }
        }

        public static double maiorValor ( double valor1, double valor2, double
                valor3){
            if((valor1 > valor2) && (valor1 > valor3)){
                return valor1;
            }else if ((valor2 > valor1) && (valor2 > valor3)){
                return valor2;
            }else{
                return valor3;
            }
        }

        public static double menorValor ( double valor1, double valor2, double
                valor3){
            if((valor1 < valor2) && (valor1 < valor3)){
                return valor1;
            }
            else if ((valor2 < valor1) && (valor2 < valor3)){
                return valor2;
            }else{
                return valor3;
            }
        }

        public static double ValorMediano ( double valor1, double valor2, double
                valor3){
            double Mav = maiorValor(valor1,valor2,valor3);
            double Mev = menorValor(valor1,valor2,valor3);
            if((Mav == valor2) && (Mev == valor3) || (Mav == valor3) && (Mev ==
                    valor2)){
                return valor1;
            }else if ((Mav == valor1) && (Mev == valor3) || (Mav == valor3) && (Mev
                    == valor1)){
                return valor2;
            }else{
                return valor3;
            }
        }

        // verifica se o ano é bissexto
        public static boolean anoBissexto(int ano){
            boolean bissexto;
            bissexto = (ano % 400 == 0) || (ano % 4 == 0 && ano % 100 != 0);
            return bissexto;
        }

        // Verificar a quantidade de divisores de um número
        public static int qtdDeDivisores ( int nro){
            int qtd = 0;
            for(int i= 1; i <= nro; i++) {
                if ( nro % i == 0) {
                    qtd ++;
                }
            }
            return qtd;
        }

        // Verificar se um numero é primo
        public static boolean ehPrimo (int nro) {
            if(qtdDeDivisores (nro) == 2) {
                return true;
            } else {
                return false;
            }
        }

        // Verificar se um numero é perfeito
        public static boolean ehNumeroPerfeito (int nro) {
            int soma = 0;
            for(int i = 1; i <= nro/2; i ++){
                if( nro % i == 0) {
                    soma += i;
                }
            }

            if( soma == nro) {
                return true;
            } else {
                return false;
            }
        }

        public static boolean nroAbundante (int nro) {
            int soma = 0;
            for(int i = 1; i <= nro/2; i ++){
                if( nro % i == 0) {
                    soma += i;
                }
            }

            if ( soma > nro) {
                return true;
            } else {
                return false;
            }
        }

        public static boolean ehCapicua (int numero) {
            int inverte = 0;
            int numeroOriginal = numero;
            int algarismo = 0;
            while (numero != 0) {
                algarismo = numero % 10;
                inverte = (inverte * 10) + algarismo;
                numero = numero / 10;
            }

            if(inverte == numeroOriginal) {
                return true;
            } else {
                return false;
            }
        }

        public static boolean saoAmigos (int a , int b) {
            int somaA = 0;
            int somaB = 0;
            for(int i = 1; i < a; i++) {
                if(a % i == 0) {
                    somaA += i;
                }
            }

            for(int i = 1; i < b; i++) {
                if (b % i == 0) {
                    somaB += i;
                }
            }

            if ((somaA == b) && (somaB == a)) {
                return true;
            } else {
                return false;
            }
        }

        // STRINGS

        // Conta quantas vogais minúsculas existem na palavra recebida
        public static int vogais(String palavra)
        {
            int total = 0;
            for(int cont = 0; cont < palavra.length(); cont++)
            {
                char letra = palavra.charAt(cont);
                if(letra == 'a' || letra == 'e' || letra =='i' || letra == 'o' || letra=='u'){
                    total++;
                } 
            }
            return total;
        }

        // Verifica se a palavra começa com a substring informada em inicio
        public static boolean verificaInicio(String palavra, String inicio)
        {
            if(palavra.startsWith(inicio)){
                return true;
            }else{
                return false;
            }
        }

        // Verifica se a palavra termina com a substring informada em fim
        public static boolean verificaFim(String palavra, String fim)
        {
            if(palavra.endsWith(fim)){
                return true;
            }else{
                return false;
            }
        }

        // Conjuga um verbo da 1ª conjugação (-ar) no presente do indicativo.
        // Recebe o radical do verbo (ex: "cant") e imprime todas as pessoas.
        public static void conjugaPresente (String verbo)
        {
            System.out.println("Eu " + verbo + "o");
            System.out.println("Tu " + verbo + "as");
            System.out.println("Ele/Ela " + verbo + "a");
            System.out.println("Nos " + verbo + "amos");
            System.out.println("Vos " + verbo + "ais");
            System.out.println("Eles/Elas " + verbo + "am");
        }

        // Conjuga um verbo da 1ª conjugação (-ar) no pretérito perfeito do indicativo.
        // Recebe o radical do verbo (ex: "cant") e imprime todas as pessoas.
        // Exemplo: cantei, cantaste, cantou, cantastes, cantaram
        public static void conjugaPassado (String verbo)
        {
            System.out.println("Eu " + verbo + "ei");
            System.out.println("Tu " + verbo + "aste");
            System.out.println("Ele/Ela " + verbo + "ou");
            System.out.println("Nos " + verbo + "amos");
            System.out.println("Vos " + verbo + "astes");
            System.out.println("Eles/Elas " + verbo + "aram");
        }

        // Conjuga um verbo da 1ª conjugação (-ar) no futuro do presente do indicativo.
        // Recebe o radical do verbo (ex: "cant") e imprime todas as pessoas.
        // Exemplo: cantarei, cantarás, cantará, cantareis, cantarão
        public static void conjugaFuturo (String verbo)
        {
            System.out.println("Eu " + verbo + "arei");
            System.out.println("Tu " + verbo + "arás");
            System.out.println("Ele/Ela " + verbo + "ará");
            System.out.println("Nos " + verbo + "aremos");
            System.out.println("Vos " + verbo + "areis");
            System.out.println("Eles/Elas " + verbo + "arão");
        }

        // Conta quantas vezes o par de caracteres (um, dois) aparece consecutivamente na palavra.
        // Percorre a palavra e verifica se o caractere atual é igual a 'um'
        // e o próximo caractere é igual a 'dois'.
        public static int contaPares(String palavra, char um, char dois)
        {
            int total = 0;
            for(int cont = 0; cont < palavra.length(); cont++)
            {            
                if(palavra.charAt(cont) == um)
                {                
                    if(palavra.charAt(cont+1) == dois)
                    {
                        total++;
                    } 
                } 
            }
            return total;
        }

        // Recebe uma string que contém várias palavras separadas por espaço
        // e retorna a quantidade de palavras da frase.
        // Usa split(" ") para dividir pelo espaço e conta os fragmentos.
        public static int contPalavras (String frase)
        {
            String[] palavras = frase.trim().split(" +");
            return palavras.length;
        }

        // Recebe uma string e retorna essa string com os caracteres em ordem invertida.
        // Percorre do último ao primeiro caractere montando uma nova string.
        public static String invertePalavra (String palavra)
        {
            String invertida = "";
            for(int i = palavra.length() - 1; i >= 0; i--)
            {
                invertida = invertida + palavra.charAt(i);
            }
            return invertida;
        }

        // Recebe duas strings e retorna a maior em ordem alfabética.
        // Usa compareTo(): se palavra1 > palavra2 alfabeticamente, retorna palavra1.
        public static String maiorPalavra (String palavra1, String palavra2)
        {
            if(palavra1.compareTo(palavra2) > 0){
                return palavra1;
            }else{
                return palavra2;
            }
        }

        // Recebe duas strings e retorna a menor em ordem alfabética.
        // Usa compareTo(): se palavra1 < palavra2 alfabeticamente, retorna palavra1.
        public static String menorPalavra (String palavra1, String palavra2)
        {
            if(palavra1.compareTo(palavra2) < 0){
                return palavra1;
            }else{
                return palavra2;
            }
        }
    }
