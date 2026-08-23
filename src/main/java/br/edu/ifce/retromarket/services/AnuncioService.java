package br.edu.ifce.retromarket.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import br.edu.ifce.retromarket.dto.AnuncioDetalhesDTO;
import br.edu.ifce.retromarket.dto.AnuncioResponseDTO;
import br.edu.ifce.retromarket.dto.CategoriaResumoDTO;
import br.edu.ifce.retromarket.dto.PlataformaResumoDTO;
import br.edu.ifce.retromarket.entities.Anuncio;
import br.edu.ifce.retromarket.entities.Completude;
import br.edu.ifce.retromarket.repositories.AnuncioRepository;
import br.edu.ifce.retromarket.repositories.CompletudeRepository;

@Service
public class AnuncioService {

    @Autowired
    private AnuncioRepository anuncioRepository;

    @Autowired
    private CompletudeRepository completudeRepository;

     // Método para retornar a lista de
    @GetMapping("/completudes")
    public List<Completude> buscarCompletudes() {
        return completudeRepository.findAll();
    }
    @PostMapping("/completudes")
    public Completude criarCompletude(Completude completude) {
        return completudeRepository.save(completude);
    }

    public Page<AnuncioResponseDTO> listarAnuncios(Pageable pageable) {
        Page<Anuncio> anuncios = anuncioRepository.findAll(pageable);

        Page<AnuncioResponseDTO> pageDTO = anuncios.map(this::toAnuncioResponseDTO);
        return pageDTO;
    };

    public Optional <AnuncioDetalhesDTO> buscarPorId(Long id) {
        Optional<Anuncio> anuncio = anuncioRepository.findById(id);
    }

    private AnuncioResponseDTO toAnuncioResponseDTO (Anuncio anuncio) {
        AnuncioResponseDTO anuncioResponseDTO = new AnuncioResponseDTO();
        anuncioResponseDTO.setId(anuncio.getId());
        anuncioResponseDTO.setTitulo(anuncio.getTitulo());
        anuncioResponseDTO.setPreco(anuncio.getPreco());
        anuncioResponseDTO.setLocalizacao(anuncio.getLocalizacao());
        
        anuncioResponseDTO.setCondicao(anuncio.getCondicao().getDescricao());
        anuncioResponseDTO.setCompletude(anuncio.getCompletude().getDescricao());
        anuncioResponseDTO.setStatus(anuncio.getStatus().getDescricao());

        if (!anuncio.getFotos().isEmpty()) {
            anuncioResponseDTO.setUrlFotoPrincipal(anuncio.getFotos().getFirst().getUrl());
        }

        
        anuncioResponseDTO.setPlatafroma(new PlataformaResumoDTO(anuncio.getPlataforma().getId(), anuncio.getPlataforma().getNome()));
        anuncioResponseDTO
        .setCategoria(new CategoriaResumoDTO(anuncio.getCategoria().getId(), anuncio.getCategoria().getNome()));

        return anuncioResponseDTO;

    }

    private Optional<AnuncioDetalhesDTO> toOptionalAnuncioDto(Optional<Anuncio> anuncio) {
        
    }

}
