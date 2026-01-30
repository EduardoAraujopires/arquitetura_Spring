package io.github.Curso_SpringBoot.arquiteturaspring.montadora.Configuration;

import io.github.Curso_SpringBoot.arquiteturaspring.montadora.HondaHRV;
import io.github.Curso_SpringBoot.arquiteturaspring.montadora.Motor;
import io.github.Curso_SpringBoot.arquiteturaspring.montadora.TipoMotor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class MontadoraConfiguration {

    @Bean(name = "motorAspirado")
    // podemos usar o @Primary
    public Motor motorAspirado(){
         var motor = new Motor();
         motor.setMotor(TipoMotor.ASPIRADO);
         motor.setCavalos(150);
         motor.setCilindragem(4);
         motor.setModelo("VHC");
         motor.setLitragem(2.0);
        return motor;
    }

    @Bean(name = "motorEletrico")
    public Motor motorELETRICO(){
        var motor = new Motor();
        motor.setMotor(TipoMotor.ELETRICO);
        motor.setCavalos(185);
        motor.setCilindragem(4);
        motor.setModelo("byd xc45");
        motor.setLitragem(1.0);
        return motor;
    }

    @Primary
    @Bean(name = "motorTurbo")
    public Motor motorTurbo(){
        var motor = new Motor();
        motor.setMotor(TipoMotor.TURBO);
        motor.setCavalos(250);
        motor.setCilindragem(4);
        motor.setModelo("corsa");
        motor.setLitragem(1.5);
        return motor;
    }

}
