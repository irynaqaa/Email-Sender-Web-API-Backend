package com.ashish.Email_API.repository;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

@Repository
public class VariableScopingRepository {
    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(VariableScopingRepository.class);

    public VariableScopingRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void demonstrateVariableScoping() {
        String sql = "DO $$ BEGIN "
                     + "DECLARE outer_var INTEGER := 0; "
                     + "outer_var := outer_var + 1; "
                     + "RAISE NOTICE 'Outer variable value: %', outer_var; "
                     + "BEGIN "
                     + "DECLARE inner_var INTEGER := 0; "
                     + "inner_var := inner_var + 2; "
                     + "RAISE NOTICE 'Inner variable value: %', inner_var; "
                     + "END; "
                     + "RAISE NOTICE 'Outer variable value after inner block: %', outer_var; "
                     + "RAISE NOTICE 'Outer variable value (repeat): %', outer_var; "
                     + "END $$;";
        try {
            jdbcTemplate.execute(sql);
        } catch (DataAccessException e) {
            logger.error("Error executing variable scoping demonstration: ", e);
        }
    }
}