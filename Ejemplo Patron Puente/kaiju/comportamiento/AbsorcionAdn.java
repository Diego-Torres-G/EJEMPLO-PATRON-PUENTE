package kaiju.comportamiento;
public class AbsorcionAdn implements AtaqueBehavior {
    @Override
    public String ejecutarAtaque(String nombreKaiju) {
        return(nombreKaiju + " muerde a su oponente y absorbe su ADN para mutar rápidamente");
    }
}