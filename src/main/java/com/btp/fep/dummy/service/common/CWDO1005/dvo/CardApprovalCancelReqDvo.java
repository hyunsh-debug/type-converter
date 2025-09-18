package com.btp.fep.dummy.service.common.CWDO1005.dvo;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class CardApprovalCancelReqDvo {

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
    @JsonProperty("ackdDmnd")
    private String ackdDmnd;
    @JsonProperty("spczDivCd")
    private String spczDivCd;
    @JsonProperty("trunUnqNo")
    private String trunUnqNo;
    @JsonProperty("wcc")
    private String wcc;
    @JsonProperty("cardNoLngt")
    private String cardNoLngt;
    @JsonProperty("cardNo")
    private String cardNo;
    @JsonProperty("inslPerd")
    private String inslPerd;
    @JsonProperty("dealAmt")
    private String dealAmt;
    @JsonProperty("cardPwd")
    private String cardPwd;
    @JsonProperty("orgauthcode")
    private String orgauthcode;
    @JsonProperty("orgauthdate")
    private String orgauthdate;
    @JsonProperty("aprvDiv")
    private String aprvDiv;
    @JsonProperty("aprvVal")
    private String aprvVal;
    @JsonProperty("emiNumber")
    private String emiNumber;
    @JsonProperty("moreInformation")
    private String moreInformation;
}
