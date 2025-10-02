package com.example.mysns;

import lombok.Data;

//게터 세터로 나눠서 두개를 어노테이션 달 수 있지만 data로 한번에 가능
@Data
public class FeedImgVO {
    private int no;
    private int feedNo;
    private byte[] image;
}
