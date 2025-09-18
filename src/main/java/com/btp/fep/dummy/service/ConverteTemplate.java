package com.btp.fep.dummy.service;

import com.btp.fep.dummy.config.webclient.Wrapper;
import com.btp.fep.dummy.config.webclient.Header;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.lang.reflect.ParameterizedType;

public abstract class ConverteTemplate<T> {

    public final Class<T> clazz;

    public ConverteTemplate() {
        this.clazz = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
    }

    // 템플릿 메소드
    public final T convert(Object request) {
        // 공통 로직: 요청 정보를 DTO로 변환
        try {
            ObjectMapper mapper = new ObjectMapper();

            String jsonValue = mapper.writeValueAsString(request);

            return mapper.readValue(jsonValue, clazz);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Convert Error");
        }
    }

    public Wrapper wrap(Header header, Object body) {
        Wrapper wrapper = new Wrapper();
        wrapper.setHeader(header);
        wrapper.setBody(body);

        return wrapper;
    }
}
