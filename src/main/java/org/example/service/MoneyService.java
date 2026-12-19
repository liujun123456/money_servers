package org.example.service;

import org.example.entity.LongHuBean;
import org.example.entity.LongHuCountBean;
import org.example.entity.NewFlowInvertor;
import org.example.entity.NiuSanConnect;
import org.example.req.TrackReq;
import org.example.resp.LhResp;
import org.example.resp.NiuSanResp;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


public interface MoneyService {

    List<NiuSanResp> queryNiuSanByName(String name);

    List<NiuSanResp> getNiuSanByNameV2(String name);

    List<NiuSanResp> queryNiuSanByCode(String code);

    List<NiuSanResp> selectConnectByNameAndTime(String type,String startTime,String endTime);

    List<NiuSanConnect> getNiuSanConnectByName(String type);

    List<LongHuCountBean> getLongHuByTime(String time) throws Exception;

    LhResp selectLhByName(String name, int page);


    void insertNiuSanConnect(String name);

    void trackPage(TrackReq trackReq);



}
