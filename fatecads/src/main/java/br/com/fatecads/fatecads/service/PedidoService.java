package br.com.fatecads.fatecads.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import br.com.fatecads.fatecads.entity.Pedido;
import br.com.fatecads.fatecads.repository.PedidoRepository;
import br.com.fatecads.fatecads.repository.ProdutoRepository;

@Service
public class PedidoService {
    
    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProdutoRepository produtoRepository;
    
    //Método para criar um pedido
    public Pedido salvarPedido(Pedido pedido){
        pedido.setDataPedido(LocalDate.now());
        for (ItemDoPedido item : pedido.getItens()){
            Produto produto = produtoRepository.findById(item.getProduto().getIdProduto()).orElseThrow(() -> new RunTimeException(message: "Produto não encontrado."));
            item.setProduto(produto);
            item.setPreco(produto.getValorProduto());
            item.atualizarSubTotal();
            item.setPedido(pedido);
        }
        pedido.atualizarTotal();
        return pedidoRepository.save(pedido);
    }

    //Método para salvar um produto
    public Pedido save(Pedido pedido){
       return produtoRepository.save(produto);
    }

    //Método para buscar todos os produtos
    public Produto findById(Integer id){
       return produtoRepository.findById(id).orElse(null);
    }

   //Método para excluir um produto pelo id
   public void deleteById(Integer id){
        produtoRepository.deleteById(id);
    }
}