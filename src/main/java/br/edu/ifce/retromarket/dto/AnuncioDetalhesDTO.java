package br.edu.ifce.retromarket.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AnuncioDetalhesDTO {

    private Long id;
    private String titulo;
    private BigDecimal preco;
    private String localizacao;
    private List<String> urlsFotos;
    private LocalDate dataDePublicacao;

    private CategoriaResumoDTO categoria;
    private PlataformaDTO plataformaDTO;
    private CondicaoDTO condicao;
    private StatusDTO status;
    private CompletudeDTO completude;

    public AnuncioDetalhesDTO() {
        this.urlsFotos = new ArrayList<>();
    }

    public AnuncioDetalhesDTO(
            Long id,
            String titulo,
            BigDecimal preco,
            String localizacao,
            List<String> urlsFotos,
            LocalDate dataDePublicacao,
            CategoriaResumoDTO categoria,
            PlataformaDTO plataformaDTO,
            CondicaoDTO condicao,
            StatusDTO status,
            CompletudeDTO completude) {

        this.id = id;
        this.titulo = titulo;
        this.preco = preco;
        this.localizacao = localizacao;
        this.urlsFotos = urlsFotos;
        this.dataDePublicacao = dataDePublicacao;
        this.categoria = categoria;
        this.plataformaDTO = plataformaDTO;
        this.condicao = condicao;
        this.status = status;
        this.completude = completude;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public List<String> getUrlsFotos() {
        return urlsFotos;
    }

    public void setUrlsFotos(List<String> urlsFotos) {
        this.urlsFotos = urlsFotos;
    }

    public void addUrlFoto(String urlFoto) {
        this.urlsFotos.add(urlFoto);
    }

    public LocalDate getDataDePublicacao() {
        return dataDePublicacao;
    }

    public void setDataDePublicacao(LocalDate dataDePublicacao) {
        this.dataDePublicacao = dataDePublicacao;
    }

    public CategoriaResumoDTO getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaResumoDTO categoria) {
        this.categoria = categoria;
    }

    public PlataformaDTO getPlataformaDTO() {
        return plataformaDTO;
    }

    public void setPlataformaDTO(PlataformaDTO plataformaDTO) {
        this.plataformaDTO = plataformaDTO;
    }

    public CondicaoDTO getCondicao() {
        return condicao;
    }

    public void setCondicao(CondicaoDTO condicao) {
        this.condicao = condicao;
    }

    public StatusDTO getStatus() {
        return status;
    }

    public void setStatus(StatusDTO status) {
        this.status = status;
    }

    public CompletudeDTO getCompletude() {
        return completude;
    }

    public void setCompletude(CompletudeDTO completude) {
        this.completude = completude;
    }
}