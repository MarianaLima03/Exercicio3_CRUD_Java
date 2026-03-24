package com.mariana.ex3.Controller;

import com.mariana.ex3.Model.PedidoModel;
import com.mariana.ex3.Repository.PedidoRepository;
import com.mariana.ex3.Service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/pedidos")
public class PedidoController {
    @Autowired
    public PedidoService pedidoService;

    @PostMapping
    public PedidoModel criarPedido(PedidoModel pedidoModel){
        return pedidoService.criarPedido(pedidoModel);
    }

    @GetMapping
    public List<PedidoModel> listarPedidos(){
        return pedidoService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<PedidoModel> buscarIdPedido(@PathVariable Long id){
        return pedidoService.buscarIdPedido(id);
    }

    @DeleteMapping("/id}")
    public void deletarPedido(@PathVariable Long id){
        pedidoService.deletarPedido(id);
    }
}
