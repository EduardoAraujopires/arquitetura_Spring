package io.github.Curso_SpringBoot.arquiteturaspring.montadora;

import java.awt.*;

public class HondaHRV extends Carro{

    public HondaHRV(Motor motor) {
        super(motor);
        setCor(Color.black);
        setModelo("HRV");
        setMontadora(Montadora.HONDA);
    }
}
