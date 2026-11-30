package com.demo.spring.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.demo.spring.entities.Emp;

@Repository
public class EmpDaoJdbcImpl implements EmpDao {

	private JdbcTemplate jdbcTemplate;

	public EmpDaoJdbcImpl(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	@Override
	public Optional<Emp> findById(Integer id) {
		String FINDER_SQL = "select * from myemp where empno=?";

		try {
			Emp e = jdbcTemplate.queryForObject(FINDER_SQL, new RowMapper<Emp>() {

				@Override
				public Emp mapRow(ResultSet rs, int rowNum) throws SQLException {

					return new Emp(rs.getInt("EMPNO"), rs.getString("NAME"), rs.getString("ADDRESS"),
							rs.getDouble("SALARY"));
				}

			}, id);
			return Optional.of(e);
		} catch (EmptyResultDataAccessException ex) {
			return Optional.empty();
		}

	}

	@Override
	public List<Emp> findAll() {

		List<Emp> empList = jdbcTemplate.query("select * from myemp", new RowMapper<Emp>() {

			@Override
			public Emp mapRow(ResultSet rs, int rowNum) throws SQLException {

				return new Emp(rs.getInt("EMPNO"), rs.getString("NAME"), rs.getString("ADDRESS"),
						rs.getDouble("SALARY"));
			}

		});
		return empList;
	}

	@Override
	public void save(Emp e) {
		String INSERT_SQL = "insert into myemp(empno,name,address,salary) values(?,?,?,?)";

		if (findById(e.getEmpNo()).isPresent()) {
			throw new RuntimeException("Employee Exists");
		} else {
			jdbcTemplate.update(new PreparedStatementCreator() {

				@Override
				public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
					PreparedStatement pst = con.prepareStatement(INSERT_SQL);
					pst.setInt(1, e.getEmpNo());
					pst.setString(2, e.getEmpName());
					pst.setString(3, e.getCity());
					pst.setDouble(4, e.getSalary());
					return pst;
				}
			});
		}

	}

	@Override
	public void update(Emp e) {
		
		String UPDATE_SQL="update myemp set name=?,address=?,salary=? where empno=?";

		if (findById(e.getEmpNo()).isPresent()) {

			jdbcTemplate.update(new PreparedStatementCreator() {

				@Override
				public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
					PreparedStatement pst = con.prepareStatement(UPDATE_SQL);
					pst.setString(1, e.getEmpName());
					pst.setString(2, e.getCity());
					pst.setDouble(3, e.getSalary());
					pst.setInt(4, e.getEmpNo());
					return pst;
				}
			});
		} else {
			throw new RuntimeException("Employee Not Found");
		}

	}

	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub

	}

}
