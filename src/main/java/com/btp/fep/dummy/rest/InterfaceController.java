package com.btp.fep.dummy.rest;

import com.btp.fep.dummy.config.webclient.Header;
import com.btp.fep.dummy.service.InterfaceStrategy;
import com.btp.fep.dummy.config.webclient.Wrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@Slf4j
public class InterfaceController {

    private final Map<String, InterfaceStrategy> interfaces;
    private final ObjectMapper objectMapper = new ObjectMapper();


    @RequestMapping("/")
    public Wrapper handleRequest(@RequestBody Wrapper request) throws JsonProcessingException {
        String uuid = UUID.randomUUID().toString().replaceAll("-", "").substring(0, 16);
        log.info("[{}] Request => \n{}", uuid, objectMapper.writeValueAsString(request));

        Header header = request.getHeader();
        String ifId = header.getStdEtxtIfId();

        if (interfaces.containsKey(ifId)) {
            InterfaceStrategy job = interfaces.get(ifId);
            Wrapper result = job.process(header, request.getBody());
            log.info("[{}] Response => \n{}", uuid, objectMapper.writeValueAsString(result));
            return result;
        } else {
            log.error("[{}] Unregistered ", uuid);
            return errorHandler(request);
        }
    }

    private Wrapper errorHandler(Wrapper request) {
        request.getHeader().setErrOcYn("Y");
        request.getHeader().setRspMsg("Unregistered interface id");

        return request;
    }
}
