package com.paperreader;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.paperreader.mapper")  // 扫描 Mapper 接口所在的包
public class PaperreaderApplication {
	public static void main(String[] args) {
		SpringApplication.run(PaperreaderApplication.class, args);
	}
}

