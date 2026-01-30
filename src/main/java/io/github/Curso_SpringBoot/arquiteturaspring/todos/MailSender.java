package io.github.Curso_SpringBoot.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class MailSender {

    public void enviar(String msg){
        System.out.println("enviado email: "+ msg);
    }
}
