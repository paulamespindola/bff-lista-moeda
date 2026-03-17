package br.com.bff_lista_moeda.http;

import br.com.bff_lista_moeda.dto.MoedasDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import java.util.List;

@FeignClient(name = "${feign.client.name}", url = "${feign.client.url}")
public interface MoedaClient {
    @RequestMapping(method = RequestMethod.GET, value = "api/v1/moedas")
    List<MoedasDto> listaMoedas();
}
