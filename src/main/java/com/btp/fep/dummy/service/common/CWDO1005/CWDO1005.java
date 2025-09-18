package com.btp.fep.dummy.service.common.CWDO1005;

import com.btp.fep.dummy.config.webclient.Header;
import com.btp.fep.dummy.service.ConverteTemplate;
import com.btp.fep.dummy.service.InterfaceStrategy;
import com.btp.fep.dummy.config.webclient.Wrapper;
import com.btp.fep.dummy.service.common.CWDO1005.dvo.CardApprovalCancelReqDvo;
import com.btp.fep.dummy.service.common.CWDO1005.dvo.CardApprovalCancelResDvo;
import com.btp.fep.dummy.service.common.CWDO1005.ivo.CardApprovalCancelReqIvo;
import com.btp.fep.dummy.service.common.CWDO1005.ivo.CardApprovalCancelResIvo;
import com.btp.fep.dummy.util.DateUtil;
import org.apache.commons.lang.RandomStringUtils;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * 신용카드 승인 및 취소
 */
@Component
public class CWDO1005 extends ConverteTemplate<CardApprovalCancelReqIvo> implements InterfaceStrategy {

    @Override
    public Wrapper process(Header header, Object body) {
        //요청 데이터
        CardApprovalCancelReqDvo req = convert(body).getData();

        //응답 데이터 파싱
        CardApprovalCancelResDvo res = new CardApprovalCancelResDvo();

        String ackdDmnd = req.getAckdDmnd();
        String ackdRply = "";

        if("1000".equals(ackdDmnd)) {
            ackdRply = "1010"; //신용승인응답
        } else if("2000".equals(ackdDmnd)) {
            ackdRply = "2010"; //신용취소응답
        } else {
            ackdRply = "9999";
        }

        res.setInttNo(req.getInttNo());
        res.setStrDivCd(req.getStrDivCd());
        res.setPosNo(req.getPosNo());
        res.setMndy(req.getMndy());
        res.setSpczSrno(req.getSpczSrno());
        res.setAckdRply(ackdRply);
        res.setSpczDivCd(req.getSpczDivCd());
        res.setRplyCd("0000");
        res.setRplyMsg("");
        res.setCardCompRplyCd("");
        res.setAckdNo(RandomStringUtils.randomNumeric(8));
        res.setCardType("N");
        res.setDealUnqNo(LocalDate.now().format(DateTimeFormatter.ofPattern("dd")) + RandomStringUtils.randomNumeric(10));
        res.setTrunNo(req.getTrunUnqNo());
        res.setWcc(req.getWcc());
        res.setCardNo(req.getCardNo());
        res.setVldPerd("");
        res.setCashRectInslMntsCnt("00");
        res.setAckdCancAmt(req.getDealAmt());
        res.setAckdDt(DateUtil.getNowDayString());
        res.setAckdHr(DateUtil.getNowTimeString());
        res.setOrglAckdDt("");
        res.setIscoCd("");
        res.setPccoCd("");
        res.setMbmrNo("");
        res.setBzopNo("");
        res.setBlan("");

        //body
        CardApprovalCancelResIvo data = new CardApprovalCancelResIvo();
        data.setData(res);

        //응답 Wrapper
        Wrapper eaiWrapper = new Wrapper();
        eaiWrapper.setHeader(header);
        eaiWrapper.setBody(data);

        return eaiWrapper;
    }
}
