package com.geekstore.backend.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.geekstore.backend.model.Produto;

@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProdutoController {

    // Criamos a lista fictícia de produtos com os IDs corretos para o Angular!
    private List<Produto> criarListaFicticia() {
        List<Produto> lista = new ArrayList<>();
        
        // ID 1: Camiseta Star Wars (Preço: R$ 89,90 conforme a tela de detalhes)
        lista.add(new Produto(1L, "Camiseta Star Wars", 89.90, "assets/camiseta.png", 10));
        
        // 👽 ID 2: Agora o Funko Pop Yoda assume o ID 2 oficialmente!
        lista.add(new Produto(2L, "Funko Pop Yoda - Star Wars", 149.90, "assets/yoda.png", 8));
        
        // 🕹️ ID 3: Agora o Console Retro assume o ID 3 oficialmente!
        lista.add(new Produto(3L, "Console Retro - 10.000 Jogos", 299.90, "assets/console.png", 5));
        
        return lista;
    }

    // Método que traz todos os produtos para a vitrine
    @GetMapping
    public List<Produto> listarProdutos() {
        return criarListaFicticia();
    }

    // 🚀 MÉTODO ATUALIZADO: Busca blindada contra erros de ID!
    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        // Varre a lista comparando os valores numéricos puros (.longValue)
        for (Produto p : criarListaFicticia()) {
            if (p.getId().longValue() == id.longValue()) {
                return p; // Encontrou o produto certo, devolve ele!
            }
        }
        return null; // Se não achar o ID, devolve vazio
    }
}