package kaiju.modelo;


import kaiju.comportamiento.AbsorcionAdn;
import kaiju.comportamiento.AtaqueBehavior;

public class KaijuTerrestre extends Kaiju {
    public KaijuTerrestre(AtaqueBehavior ataqueBehavior) {
        super("Godzilla", ataqueBehavior);
    }

    @Override
    public String rugir() {
        return "SKREEEONK!";
    }

      @Override
    public Kaiju evolucionar() {
        return new KaijuMutante(new AbsorcionAdn());
    }

    @Override
    public String getImagen() {
        return "kaiju\\recursos\\godzilla.png";
    }

    @Override
    public String getSonido() {
        return "kaiju\\recursos\\godzilla.wav";
    }

    @Override
    public String getMensaje() {
        return "GODZILLA";
    }
}
