package com.vehicle.domains.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class BasePage <T>{
    private long total = 0L;
    private int pages;
    private List<T> list;

    public static <T>BasePage<T> generateResult(int pages,long total,List<T> list){
        BasePage<T> result = new BasePage<>();
        result.setPages(pages);
        result.setTotal(total);
        result.setList(list);
        return result;
    }
}
