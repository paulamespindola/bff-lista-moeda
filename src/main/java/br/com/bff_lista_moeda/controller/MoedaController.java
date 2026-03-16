package br.com.bff_lista_moeda.controller;

import br.com.bff_lista_moeda.dto.MoedasDto;
import br.com.bff_lista_moeda.service.MoedaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/moedas")
public class MoedaController {

    @Autowired
    private MoedaService moedaService;

    @GetMapping
    public ResponseEntity<List<MoedasDto>> listarMoedas() {
        return new ResponseEntity<>(moedaService.listarMoedas(), HttpStatus.OK);
    }
}
