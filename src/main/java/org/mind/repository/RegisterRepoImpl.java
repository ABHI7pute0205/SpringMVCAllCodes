package org.mind.repository;

import org.mind.model.RegisterModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
@Repository
public class RegisterRepoImpl implements RegisterRepo{

	@Autowired
	JdbcTemplate jdbcTemplate;
	
    @Override
    public int add(RegisterModel rm) {

        String sql = "insert into employee(name,email,salary) values (?,?,?)";

        return jdbcTemplate.update(
                sql,
                rm.getName(),
                rm.getEmail(),   // 🔴 FIX ORDER
                rm.getSalary()
        );
    }

}
