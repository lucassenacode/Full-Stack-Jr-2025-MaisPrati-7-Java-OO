package br.com.codifica.exercicio7;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends Identificavel<ID>, ID> implements IRepository<T, ID> {

    
    private final Map<ID, T> storage = new HashMap<>();

    @Override
    public void salvar(T entidade) {
        if (entidade == null) {
            throw new IllegalArgumentException("A entidade não pode ser nula.");
        }
        storage.put(entidade.getId(), entidade);
    }

    @Override
    public Optional<T> buscarPorId(ID id) {
    
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> listarTodos() {
       
        return List.copyOf(storage.values());
    }

    @Override
    public void remover(ID id) {
       
        if (!storage.containsKey(id)) {
           
            throw new EntidadeNaoEncontradaException("Entidade com ID " + id + " não encontrada para remoção.");
        }
        storage.remove(id);
    }
}