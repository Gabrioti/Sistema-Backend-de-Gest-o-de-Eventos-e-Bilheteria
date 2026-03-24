public class Evento {
    private String nomeEvento;
    private String dataEvento;
    private int capacidadeEvento;
    private int ingressosDisponiveis;  

    Evento(String nomeEvento, String dataEvento, int capacidadeEvento){
        this.nomeEvento = nomeEvento;
        this.dataEvento = dataEvento;
        this.capacidadeEvento = capacidadeEvento;
        this.ingressosDisponiveis = capacidadeEvento;
    }

    public String getNomeEvento() {
        return nomeEvento;
    }

    public String getDataEvento() {
        return dataEvento;
    }

    public int getCapacidadeEvento() {
        return capacidadeEvento;
    }

    public int getIngressosDisponiveis() {
        return ingressosDisponiveis;
    }
    public boolean registrarVenda(){
        if(ingressosDisponiveis > 0){
            ingressosDisponiveis--;
            return true;    
        } else {
            System.out.println("Desculpe, não há mais ingressos disponíveis para este evento.");
            return false;
        }
    }
}
