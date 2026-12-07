package com.br.DiegoMelo.ToDoList.Database.Repository;

import com.br.DiegoMelo.ToDoList.Database.Entity.ToDoListEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// classe que possui os metodos de persistencia e busca do banco de dados
// passamos a classe jpa para a interface herdar seus metodos como save, create e etc
// passamos a entidade que ela ira gernciar que todolistentity e o sua chave primaria que é seu identificador
public interface TodoRepository extends JpaRepository <ToDoListEntity,Long> {


}
