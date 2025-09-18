package com.btp.fep.dummy.service.common.CWDO1005.dvo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class CardApprovalCancelResDvo {

    @JsonProperty("inttNo")
    private String inttNo;
    @JsonProperty("strDivCd")
    private String strDivCd;
    @JsonProperty("posNo")
    private String posNo;
    @JsonProperty("mndy")
    private String mndy;
    @JsonProperty("spczSrno")
    private String spczSrno;
    @JsonProperty("ackdRply")
    private String ackdRply;
    @JsonProperty("spczDivCd")
    private String spczDivCd;
    @JsonProperty("rplyCd")
    private String rplyCd;
    @JsonProperty("rplyMsg")
    private String rplyMsg;
    @JsonProperty("cardCompRplyCd")
    private String cardCompRplyCd;
    @JsonProperty("ackdNo")
    private String ackdNo;
    @JsonProperty("cardType")
    private String cardType;
    @JsonProperty("dealUnqNo")
    private String dealUnqNo;
    @JsonProperty("trunNo")
    private String trunNo;
    @JsonProperty("wcc")
    private String wcc;
    @JsonProperty("cardNo")
    private String cardNo;
    @JsonProperty("vldPerd")
    private String vldPerd;
    @JsonProperty("cashRectInslMntsCnt")
    private String cashRectInslMntsCnt;
    @JsonProperty("ackdCancAmt")
    private String ackdCancAmt;
    @JsonProperty("ackdDt")
    private String ackdDt;
    @JsonProperty("ackdHr")
    private String ackdHr;
    @JsonProperty("orglAckdDt")
    private String orglAckdDt;
    @JsonProperty("iscoCd")
    private String iscoCd;
    @JsonProperty("pccoCd")
    private String pccoCd;
    @JsonProperty("mbmrNo")
    private String mbmrNo;
    @JsonProperty("bzopNo")
    private String bzopNo;
    @JsonProperty("blan")
    private String blan;
}
