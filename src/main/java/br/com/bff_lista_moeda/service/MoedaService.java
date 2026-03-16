package br.com.bff_lista_moeda.service;

import br.com.bff_lista_moeda.dto.MoedasDto;
import br.com.bff_lista_moeda.http.MoedaClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MoedaService {

    @Autowired
    private MoedaClient moedaClient;

    public List<MoedasDto> listarMoedas() {
       return moedaClient.listaMoedas();
    }
}
