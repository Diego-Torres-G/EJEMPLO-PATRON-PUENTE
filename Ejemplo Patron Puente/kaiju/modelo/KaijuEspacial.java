package kaiju.modelo;

import kaiju.comportamiento.AlientoAtomico;
import kaiju.comportamiento.AtaqueBehavior;

public class KaijuEspacial extends Kaiju {
    public KaijuEspacial(AtaqueBehavior ataqueBehavior) {
        super("Gigan", ataqueBehavior);
    }

    @Override
    public String rugir() {
        return "Un chirrido metálico y alienígena rompe los tímpanos de los ciudadanos";
    }

     @Override
    public Kaiju evolucionar() {
        return new KaijuTerrestre(new AlientoAtomico());
    }

    @Override
    public String getImagen() {
        return "kaiju\\recursos\\gigan.png";
    }

    @Override
    public String getSonido() {
        return "kaiju\\recursos\\gigan.wav";
    }

    @Override
    public String getMensaje() {
        return "GIGAN";
    }
}