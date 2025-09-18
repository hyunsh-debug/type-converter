package com.btp.fep.dummy.config.webclient;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.modelmapper.ModelMapper;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@ToString
public class Wrapper<T> {
    private Header header;

    private T body;

    public Wrapper() {}

    public Wrapper(T body) {
        this.header = Header.of();
        this.body = body;
    }

    public Wrapper(String ifId, T body) {
        this.header = Header.ofIfId(ifId);
        this.body = body;
    }

    public <R> Wrapper<R> newResInstance() {
        Wrapper<R> newEaiWrapper = new Wrapper();

        ModelMapper modelMapper = new ModelMapper();

        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        Header newHeader = modelMapper.map(this.header, Header.class);
        newHeader.setErrOcYn("N");
        newHeader.setRspSysStdEtxtRcvT(now);

        newEaiWrapper.setHeader(newHeader);

        return newEaiWrapper;
    }
}
