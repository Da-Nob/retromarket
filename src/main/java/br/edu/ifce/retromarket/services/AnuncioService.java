package br.edu.ifce.retromarket.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


import br.edu.ifce.retromarket.entities.Anuncio;
import br.edu.ifce.retromarket.entities.Completude;
import br.edu.ifce.retromarket.repositories.AnuncioRepository;
import br.edu.ifce.retromarket.repositories.CompletudeRepository;

@Service
public class AnuncioService {

    @Autowired
    private AnuncioRepository anuncioRepository;
    private CompletudeRepository repository;

     // Método para retornar a lista de
    @GetMapping("/completudes")
    public List<Completude> buscarCompletudes() {
        return repository.findAll();
    }

    @PostMapping("/completudes")
    public Completude criarCompletude(Completude completude) {
        return repository.save(completude);
    }

    public List<Anuncio> listarAnuncios() {
        return anuncioRepository.findAll();
    };

}
