package org.liu.pojo;

import lombok.Data;

/**
 * @Author lzs
 * @Date 2022/6/30 17:21
 **/
@Data
public class NoticeMessage {
    private Integer id;
    private String content;

    @Override
    public String toString() {
        return "NoticeMessage{" +
                "id=" + id +
                ", content='" + content + '\'' +
                '}';
    }
}
