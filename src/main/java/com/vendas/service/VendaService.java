package com.vendas.service;

import com.vendas.entity.Venda;
import com.vendas.entity.ItemVenda;
import com.vendas.repository.VendaRepository;
import com.vendas.repository.ItemVendaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ItemVendaRepository itemVendaRepository;

    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    public List<Venda> listarPorCliente(Long clienteId) {
        return vendaRepository.findByClienteId(clienteId);
    }

    public List<Venda> listarPorStatus(String status) {
        return vendaRepository.findByStatus(status);
    }

    public Optional<Venda> buscarPorId(Long id) {
        return vendaRepository.findById(id);
    }

    public List<ItemVenda> buscarItens(Long vendaId) {
        return itemVendaRepository.findByVendaId(vendaId);
    }

    @Transactional
    public Venda salvar(Venda venda) {
        return vendaRepository.save(venda);
    }

    @Transactional
    public Venda atualizar(Long id, Venda vendaAtualizada) {
        Optional<Venda> vendaExistente = vendaRepository.findById(id);
        if (vendaExistente.isPresent()) {
            Venda venda = vendaExistente.get();
            venda.setStatus(vendaAtualizada.getStatus());
            venda.setObservacoes(vendaAtualizada.getObservacoes());
            return vendaRepository.save(venda);
        }
        return null;
    }

    @Transactional
    public void deletar(Long id) {
        vendaRepository.deleteById(id);
    }

    @Transactional
    public ItemVenda adicionarItem(ItemVenda itemVenda) {
        return itemVendaRepository.save(itemVenda);
    }

    @Transactional
    public void removerItem(Long itemId) {
        itemVendaRepository.deleteById(itemId);
    }

}
