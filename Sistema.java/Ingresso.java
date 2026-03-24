public class Ingresso{
private float valorBase;
private Evento evento;
private Comprador dono;

    Ingresso(float valorBase, Evento evento, Comprador dono){
        this.valorBase = valorBase;
        this.evento = evento;
        this.dono = dono;
    }

    float calcularPrecoFinal(){
        float precoFinal = valorBase;
        if(dono.isEstudante()){
            precoFinal *= 0.5; // Desconto de 50% para estudantes
        }
        return precoFinal;
    }

    void exibirDetalhes(){
        System.out.println("Evento: " + evento.getNomeEvento());
        System.out.println("Data: " + evento.getDataEvento());
        System.out.println("Comprador: " + dono.getNome());
        System.out.println("Estudante: " + dono.isEstudante());
        System.out.println("Preço Final: R$ " + calcularPrecoFinal());
    }

    

}