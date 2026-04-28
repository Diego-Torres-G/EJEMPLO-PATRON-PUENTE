package kaiju.comportamiento;
public class AlientoAtomico implements AtaqueBehavior {
    @Override
    public String ejecutarAtaque(String nombreKaiju) {
        return(nombreKaiju + " dispara un devastador rayo de Aliento Atómico");
    }
}

