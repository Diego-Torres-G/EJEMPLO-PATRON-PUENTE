package kaiju.modelo;

import kaiju.comportamiento.AlientoAtomico;
import kaiju.comportamiento.AtaqueBehavior;
import kaiju.comportamiento.SierrasCirculares;

public class KaijuMutante extends Kaiju {

    private boolean mutado = false;

    public KaijuMutante(AtaqueBehavior ataqueBehavior) {
        super("Orga", ataqueBehavior);
    }

    @Override
    public String rugir() {
        return "Un rugido gutural y distorsionado resuena";
    }

    @Override
    public Kaiju evolucionar() {
        if (!mutado) {
            this.setAtaqueBehavior(new AlientoAtomico());
            mutado = true;
            return this;
        }
        return new KaijuEspacial(new SierrasCirculares());
    }

    @Override
    public String getImagen() {
        return mutado ? "kaiju\\recursos\\orgamutado.png" : "kaiju\\recursos\\orga.png";
    }

    @Override
    public String getSonido() {
        return "kaiju\\recursos\\orga.wav";
    }

    @Override
    public String getMensaje() {
        return mutado ? "MUTACIÓN COMPLETADA" : "ORGA DETECTADO";
    }
}