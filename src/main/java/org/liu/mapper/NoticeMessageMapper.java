package org.liu.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.liu.pojo.NoticeMessage;

import java.util.List;

/**
 * @Author lzs
 * @Date 2022/6/30 17:23
 **/
@Mapper
public interface NoticeMessageMapper {
    List<NoticeMessage> findAll();

    NoticeMessage findById(Integer id);

    void save(NoticeMessage noticeMessage);

    void update(NoticeMessage noticeMessage);
}
