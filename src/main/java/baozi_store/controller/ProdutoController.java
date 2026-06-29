package baozi_store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import baozi_store.model.Produto;
import baozi_store.repository.ProdutoRepository;
import java.util.Optional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/produtos")

public class ProdutoController {
	
	@Autowired
	private ProdutoRepository produtoRepository;
	
	@PostMapping
	public Produto cadastrarProduto (@RequestBody Produto produto) {
		return produtoRepository.save(produto);
	}
	
	@GetMapping
	public List<Produto> listarProdutos() {
		return produtoRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Optional<Produto> buscarProdutoPorId(@PathVariable Long id) {
		return produtoRepository.findById(id);
	}
	
	@DeleteMapping("/{id}")
	public void excluirProduto(@PathVariable Long id) {
		produtoRepository.deleteById(id);
	}

}
