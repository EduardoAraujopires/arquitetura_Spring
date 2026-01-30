package io.github.Curso_SpringBoot.arquiteturaspring.montadora;

import java.awt.*;

public class Carro {
     private String modelo;
     private Montadora montadora;
     private Color cor;
     private Motor motor;

    public Carro(Motor motor) {
        this.motor = motor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Montadora getMontadora() {
        return montadora;
    }

    public void setMontadora(Montadora montadora) {
        this.montadora = montadora;
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
    }

    public Motor getMotor() {
        return motor;
    }

    public void setMotor(Motor motor) {
        this.motor = motor;
    }

    public CarroStatus darIngnicao(Chave chave) {
        if(chave.getMontadora() != this.montadora){
            return new CarroStatus("Nao é possivel ligar o carro, montadora diferente");
        }
        return new CarroStatus("Carro funcionando, com o motor: " + motor);
    }

}
