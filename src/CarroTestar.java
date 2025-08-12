public class CarroTestar {
    public static void main(String[] args) {
        
        Carro c1 = new Carro();

        c1.nome = "Uno";
        c1.marca = "Fiat";
        c1.ano = 2015;
        c1.vel = 60;

        c1.acelerar(20);
        System.out.println("Velocidade: " + c1.vel + " km/h");

        c1.frear(30);
        System.out.println("Velocidade apos usar o metodo frear: " + c1.vel + "km/h"); //vai aparecer no print a "vel" + acelerar, depois vai aparecer a acelerar menos a frear, pois o codigo rodou.
    } 
}
