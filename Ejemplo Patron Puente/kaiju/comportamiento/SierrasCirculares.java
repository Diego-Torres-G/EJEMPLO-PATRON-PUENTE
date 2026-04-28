package kaiju.comportamiento;
public class SierrasCirculares implements AtaqueBehavior {
    @Override
    public String ejecutarAtaque(String nombreKaiju) {
        return (nombreKaiju + " activa las sierras de su pecho y corta todo a su paso");
    }
}