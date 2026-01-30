package io.github.Curso_SpringBoot.arquiteturaspring.montadora;

public class Motor {
    private TipoMotor motor;
    private Integer cavalos;
    private Double litragem;
    private String modelo;
    private Integer cilindragem;

    public TipoMotor getMotor() {
        return motor;
    }

    public void setMotor(TipoMotor motor) {
        this.motor = motor;
    }

    public Integer getCavalos() {
        return cavalos;
    }

    public void setCavalos(Integer cavalos) {
        this.cavalos = cavalos;
    }

    public Double getLitragem() {
        return litragem;
    }

    public void setLitragem(Double litragem) {
        this.litragem = litragem;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getCilindragem() {
        return cilindragem;
    }

    public void setCilindragem(Integer cilindragem) {
        this.cilindragem = cilindragem;
    }

    @Override
    public String toString() {
        return "Motor{" +
                "motor=" + motor +
                ", cavalos=" + cavalos +
                ", litragem=" + litragem +
                ", modelo='" + modelo + '\'' +
                ", cilindragem=" + cilindragem +
                '}';
    }
}
