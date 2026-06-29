package baozi_store.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import baozi_store.repository.ClienteRepository;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import baozi_store.model.Cliente;
import java.util.Optional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.DeleteMapping;

@RestController
@RequestMapping("/clientes")

public class ClienteController {
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	@PostMapping
	public Cliente cadastrarCliente (@RequestBody Cliente cliente) {
		return clienteRepository.save(cliente);
	}
	
	@GetMapping
	public List<Cliente> listarClientes() {
		return clienteRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public Optional<Cliente> buscarClientePorId(@PathVariable Long id) {
		return clienteRepository.findById(id);
	}
	
	@DeleteMapping("/{id}")
	public void excluirCliente(@PathVariable Long id) {
		clienteRepository.deleteById(id);
	}

}
