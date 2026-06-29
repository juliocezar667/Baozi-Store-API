package baozi_store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import baozi_store.model.Pedido;
import baozi_store.model.Produto;
import baozi_store.repository.ProdutoRepository;
import java.util.Optional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;
import baozi_store.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")

public class PedidoController {
	
	@Autowired
	private PedidoRepository pedidoRepository;
	
	@PostMapping
	public Pedido cadastrarPedido (@RequestBody Pedido pedido) {
		return pedidoRepository.save(pedido);
	}
	
	@GetMapping
	public List<Pedido> listarPedidos() {
		return pedidoRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Optional<Pedido> buscarPedidoPorId(@PathVariable Long id) {
		return pedidoRepository.findById(id);
	}
	
	@DeleteMapping("/{id}")
	public void excluirPedido(@PathVariable Long id) {
		pedidoRepository.deleteById(id);
	}

	
}

