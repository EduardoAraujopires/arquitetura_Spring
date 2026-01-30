package io.github.Curso_SpringBoot.arquiteturaspring.todos;

import org.springframework.stereotype.Service;

@Service
public class TodoService {

    private final TodoRepository repository;
    private final TodoValidation validation;
    private final MailSender sender;

    public TodoService(TodoRepository repository, TodoValidation validation, MailSender sender ) {
        this.repository = repository;
        this.validation = validation;
        this.sender  = sender;
    }

    public TodoEntity salve (TodoEntity todoNovo){
        validation.validar(todoNovo);
        return repository.save(todoNovo);
    }

    public void atualizarStatus(TodoEntity todo){
        repository.save(todo);
        String concluido = todo.getConcluido() == Boolean.TRUE ? "Concluido" : "False";
        sender.enviar("Todo "+ todo.getDescricao() + " foi " + concluido);
    }

    public TodoEntity buscar(Integer id){
        return repository.findById(id).orElse(null);
    }
}
