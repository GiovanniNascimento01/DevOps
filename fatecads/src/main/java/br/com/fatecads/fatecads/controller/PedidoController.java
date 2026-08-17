package br.com.fatecads.fatecads.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import br.com.fatecads.fatecads.entity.Aluno;
import br.com.fatecads.fatecads.entity.Pedido;
import br.com.fatecads.fatecads.service.AlunoService;
import br.com.fatecads.fatecads.service.PedidoService;
import br.com.fatecads.fatecads.service.ProdutoService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
@RequestMapping("/pedidos")
public class PedidoController {
    
   @Autowired
   private PedidoService pedidoService;

   @Autowired
   private AlunoService alunoService;

   @Autowired
   private ProdutoService produtoService;

   @PostMapping
   @ResponseBody 
   public Pedido salvarPedido(@RequestBody Pedido pedido) {
       return pedidoService.salvarPedido(pedido);
   }

   @GetMapping("/criar")
   public String criarForm(Model model) {
      model.addAttribute("pedido", new Pedido());
      List<Aluno> alunos = alunoService.findAll();
      model.addAttribute("alunos", alunos);
      List<Aluno> produtos = produtoService.findAll();
      model.addAttribute("produtos", produtos);
      return "pedido/formularioPedido";
   }
   
   
   
}
