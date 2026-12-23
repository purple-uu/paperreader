package com.paperreader.mapper;

import com.paperreader.entity.Document;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DocumentMapper {

    @Insert("INSERT INTO t_document (title, original_filename, file_path, file_size, user_id) " +
            "VALUES (#{title}, #{originalFilename}, #{filePath}, #{fileSize}, #{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Document document);

    @Select("SELECT * FROM t_document WHERE id = #{id}")
    Document selectById(Long id);

    @Select("SELECT * FROM t_document ORDER BY id DESC")
    List<Document> selectAll();

    @Delete("DELETE FROM t_document WHERE id = #{id}")
    int deleteById(Long id);
}
