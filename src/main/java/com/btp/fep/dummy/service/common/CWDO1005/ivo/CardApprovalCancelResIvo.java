package com.btp.fep.dummy.service.common.CWDO1005.ivo;

import com.btp.fep.dummy.service.common.CWDO1005.dvo.CardApprovalCancelResDvo;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
public class CardApprovalCancelResIvo {
    /**
    * 카드 승인 및 취소 Res Ivo
    */
    @JsonProperty("DATA")
    private CardApprovalCancelResDvo data; /*응답코드 */
}
