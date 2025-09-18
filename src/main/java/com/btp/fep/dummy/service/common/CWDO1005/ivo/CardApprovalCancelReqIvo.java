package com.btp.fep.dummy.service.common.CWDO1005.ivo;

import com.btp.fep.dummy.service.common.CWDO1005.dvo.CardApprovalCancelReqDvo;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CardApprovalCancelReqIvo {

    /**
     * 카드 승인 및 취소 Req Ivo
     */
    @JsonProperty("DATA")
    private CardApprovalCancelReqDvo data; /*Data*/
}
