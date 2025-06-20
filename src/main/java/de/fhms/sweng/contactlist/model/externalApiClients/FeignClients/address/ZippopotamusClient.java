package de.fhms.sweng.contactlist.model.externalApiClients.FeignClients.address;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
    name = "zippopotamusClient",
    url = "https://api.zippopotam.us",
    fallbackFactory = ZippopotamusClientFallbackFactory.class
)
public interface ZippopotamusClient {

    @GetMapping("/{country}/{state}/{city}")
    Map<String, Object> getZipsForCity(@PathVariable("country") String country,
                                       @PathVariable("state") String state,
                                       @PathVariable("city") String city);
}
