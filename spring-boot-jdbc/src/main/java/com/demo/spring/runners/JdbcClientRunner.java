package com.demo.spring.runners;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.RowCallbackHandler;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Component;

@Component
public class JdbcClientRunner implements CommandLineRunner {

	private JdbcClient jdbcClient;
	
	public JdbcClientRunner(JdbcClient jdbcClient) {
		this.jdbcClient = jdbcClient;
	}

	@Override
	public void run(String... args) throws Exception {
		jdbcClient.sql("select * from myemp where empno=?")
		.param(1, 104)
		.query(new RowCallbackHandler() {
			
			@Override
			public void processRow(ResultSet rs) throws SQLException {
				System.out.println(rs.getInt("EMPNO")+" "+rs.getString("NAME")+" "+rs.getString("ADDRESS")+" "+rs.getDouble("SALARY"));

				
			}
		});
		

	}

}
