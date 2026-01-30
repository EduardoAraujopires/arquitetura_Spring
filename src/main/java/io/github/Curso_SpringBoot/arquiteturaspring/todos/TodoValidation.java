package io.github.Curso_SpringBoot.arquiteturaspring.todos;

import org.springframework.stereotype.Component;

@Component
public class TodoValidation {

    public final TodoRepository repository;

    public TodoValidation(TodoRepository repository) {
        this.repository = repository;
    }

    public void validar (TodoEntity todo){
      if(existsTodoComDescricao(todo.getDescricao()) ){
        throw new IllegalArgumentException("Já existe um Todo com essa descricao");
      }
    }

    public boolean existsTodoComDescricao(String descricao){
       return repository.existsByDescricao(descricao);
    }

}
