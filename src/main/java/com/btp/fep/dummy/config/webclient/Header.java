package com.btp.fep.dummy.config.webclient;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Getter
@Setter
@ToString
public class Header {

    @JsonProperty(value = "STD_ETXT_UNQ_ID")
    private String stdEtxtUnqId;

    @JsonProperty(value = "STD_ETXT_IF_ID")
    private String stdEtxtIfId;

    @JsonProperty(value = "CHNL_MEDI_DV_CD")
    private String chnlMediDvCd;

    @JsonProperty(value = "STD_ETXT_AK_PRG_ID")
    private String stdEtxtAkPrgId;

    @JsonProperty(value = "ERR_OC_YN")
    private String errOcYn;

    @JsonProperty(value = "RSP_MSG")
    private String rspMsg;

    @JsonProperty(value = "RSP_DTL_MSG")
    private String rspDtlMsg;

    @JsonProperty(value = "LGN_USR_ID")
    private String lgnUsrId;

    @JsonProperty(value = "SEND_IP")
    private String sendIp;

    @JsonProperty(value = "RCV_IP")
    private String rcvIp;

    @JsonProperty(value = "CLNT_STD_ETXT_SEND_T")
    private String clntStdEtxtSendT;

    @JsonProperty(value = "STD_ETXT_SEND_T")
    private String stdEtxtSendT;

    @JsonProperty(value = "RSP_SYS_STD_ETXT_RCV_T")
    private String rspSysStdEtxtRcvT;

    @JsonProperty(value = "RSP_SYS_STD_ETXT_SEND_T")
    private String rspSysStdEtxtSendT;

    public Header() { }

    public static Header of() {
        Header header = new Header();
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        header.setClntStdEtxtSendT(now);

        return header;
    }

    public static Header ofIfId(String ifId) {
        Header header = new Header();
        header.setStdEtxtIfId(ifId);
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
        header.setClntStdEtxtSendT(now);
        return header;
    }
}
