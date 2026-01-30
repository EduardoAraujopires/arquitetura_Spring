package io.github.Curso_SpringBoot.arquiteturaspring;

import io.github.Curso_SpringBoot.arquiteturaspring.todos.TodoEntity;
import io.github.Curso_SpringBoot.arquiteturaspring.todos.TodoValidation;
import org.springframework.stereotype.Component;

@Component
public class BeanGerenciado {

    private TodoValidation validation;

    public BeanGerenciado(TodoValidation validation) {
        this.validation = validation;
    }

    public void validar(){
        var todo = new TodoEntity();
        validation.validar(todo);
    }
}
