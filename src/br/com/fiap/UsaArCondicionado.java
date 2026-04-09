package br.com.fiap;

public class UsaArCondicionado {
    public static void main(String[] args) {
        ArCondicionado arcondicionado1 = new ArCondicionado();
        arcondicionado1.modo = "esfriar";
        arcondicionado1.temperatura = 23;
        arcondicionado1.trocarModo("esfriar");
       arcondicionado1.diminuirTemperatura();
        arcondicionado1.diminuirTemperatura();
        System.out.println("Temperatura atual: " + arcondicionado1.temperatura + "Modo atual: " + arcondicionado1.modo);
    }
}
