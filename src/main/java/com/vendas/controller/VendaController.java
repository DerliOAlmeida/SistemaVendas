package com.vendas.controller;

import com.vendas.entity.Venda;
import com.vendas.service.VendaService;
import com.vendas.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@Controller
@RequestMapping("/vendas")
public class VendaController {

    @Autowired
    private VendaService vendaService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("vendas", vendaService.listarTodas());
        return "vendas/lista";
    }

    @GetMapping("/nova")
    public String novoFormulario(Model model) {
        model.addAttribute("venda", new Venda());
        model.addAttribute("clientes", clienteService.listarAtivos());
        return "vendas/formulario";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Venda venda) {
        vendaService.salvar(venda);
        return "redirect:/vendas";
    }

    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        Optional<Venda> venda = vendaService.buscarPorId(id);
        if (venda.isPresent()) {
            model.addAttribute("venda", venda.get());
            model.addAttribute("clientes", clienteService.listarAtivos());
            return "vendas/formulario";
        }
        return "redirect:/vendas";
    }

    @PostMapping("/{id}/atualizar")
    public String atualizar(@PathVariable Long id, @ModelAttribute Venda venda) {
        vendaService.atualizar(id, venda);
        return "redirect:/vendas";
    }

    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        vendaService.deletar(id);
        return "redirect:/vendas";
    }

    @GetMapping("/{id}")
    public String visualizar(@PathVariable Long id, Model model) {
        Optional<Venda> venda = vendaService.buscarPorId(id);
        if (venda.isPresent()) {
            model.addAttribute("venda", venda.get());
            model.addAttribute("itens", vendaService.buscarItens(id));
            return "vendas/detalhes";
        }
        return "redirect:/vendas";
    }

}
