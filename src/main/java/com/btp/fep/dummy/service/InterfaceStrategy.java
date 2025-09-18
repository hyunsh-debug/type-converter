package com.btp.fep.dummy.service;

import com.btp.fep.dummy.config.webclient.Wrapper;
import com.btp.fep.dummy.config.webclient.Header;

public interface InterfaceStrategy {
    Wrapper process(Header header, Object body);
}
