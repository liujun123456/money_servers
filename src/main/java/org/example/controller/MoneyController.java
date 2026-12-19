package org.example.controller;

import org.example.dto.ResponseDTO;
import org.example.entity.LongHuBean;
import org.example.entity.LongHuCountBean;
import org.example.entity.NiuSanConnect;
import org.example.req.TrackReq;
import org.example.resp.LhResp;
import org.example.resp.NiuSanResp;
import org.example.service.MoneyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/money")
@Validated
public class MoneyController {

    @Autowired
    private MoneyService moneyService;


    @GetMapping("niuSan/{name}")
    public ResponseDTO<List<NiuSanResp>> getNiuSanByName(@PathVariable String name){

        return ResponseDTO.success(moneyService.queryNiuSanByName(name));
    }

    @GetMapping("niuSanv2/{name}")
    public ResponseDTO<List<NiuSanResp>> getNiuSanByNameV2(@PathVariable String name){

        return ResponseDTO.success(moneyService.getNiuSanByNameV2(name));
    }


    @GetMapping("symbol/{code}")
    public ResponseDTO<List<NiuSanResp>> getNiuSanBySymbol(@PathVariable String code){
        return ResponseDTO.success(moneyService.queryNiuSanByCode(code));
    }

    @GetMapping("niusan/connect/{type}/{startTime}/{endTime}")
    public ResponseDTO<List<NiuSanResp>> getSymbolByTime(@PathVariable String type,@PathVariable String startTime,@PathVariable String endTime){
        return ResponseDTO.success(moneyService.selectConnectByNameAndTime(type,startTime,endTime));
    }

    @GetMapping("niuSan/connection/{type}")
    public ResponseDTO<List<NiuSanConnect>> getNiuSanConnectByName(@PathVariable String type){
        return ResponseDTO.success(moneyService.getNiuSanConnectByName(type));
    }

    @GetMapping("longhu/{time}")
    public ResponseDTO<List<LongHuCountBean>> getLongHuByTime(@PathVariable String time){
        try {
            return ResponseDTO.success(moneyService.getLongHuByTime(time));
        }catch (Exception e){
            return ResponseDTO.success(new ArrayList<>());
        }
    }

    @GetMapping("longhu/list/{name}/{page}")
    public ResponseDTO<LhResp> getLongHuByName(@PathVariable String name,@PathVariable int page){
        try {
            return ResponseDTO.success(moneyService.selectLhByName(name,page));
        }catch (Exception e){
            return ResponseDTO.success(new LhResp());
        }
    }

    @PostMapping("track/page")
    public ResponseDTO<String> trackPage(@RequestBody TrackReq req){
        moneyService.trackPage(req);

        return ResponseDTO.success("");
    }

}
