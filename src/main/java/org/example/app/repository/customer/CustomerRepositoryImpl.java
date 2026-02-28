package org.example.app.repository.customer;

import org.example.app.dto.CustomerDtoRequest;
import org.example.app.entity.Customer;
import org.example.app.mapper.CustomerRowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.namedparam.SqlParameterSource;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;
import java.util.Optional;

@Repository("CustomerRepository")
public class CustomerRepositoryImpl implements CustomerRepository{
    NamedParameterJdbcTemplate template;

    @Autowired
    public CustomerRepositoryImpl(DataSource dataSource) {
        template = new NamedParameterJdbcTemplate(dataSource);
    }

    @Override
    public boolean create(CustomerDtoRequest req){
        String sql = "INSERT INTO customers (name,address, phone) " +
                "VALUES (:name, :address, :phone)";
        SqlParameterSource paramSource = new MapSqlParameterSource()
                .addValue("name",req.name())
                .addValue("address",req.address())
                .addValue("phone",req.phone());
        return template.update(sql,paramSource) > 0;
    }

    @Override
    public Optional<List<Customer>> fetchAll(){
        String sql = "SELECT * FROM customers";
        Optional<List<Customer>> optional;
        try{
            optional = Optional.of(template.query(sql,new CustomerRowMapper()));
        }catch (Exception ex){
            optional = Optional.empty();
        }
        return optional;
    }

    @Override
    public Optional<Customer> fetchById(Long id){
        String sql = "SELECT * FROM customers " +
                "WHERE id = :id";
        SqlParameterSource paramSource =
                new MapSqlParameterSource("id", id);
        Optional<Customer> optional;
        try {
            optional = Optional.ofNullable(template
                    .queryForObject(sql, paramSource, new CustomerRowMapper()));
        }catch (Exception e){
            optional = Optional.empty();
        }
        return optional;
    }

    @Override
    public boolean updateById(Long id, CustomerDtoRequest request) {
        String sql = "UPDATE customers " +
                "SET name = :name, address = :address, " +
                "phone = :phone " +
                "WHERE id = :id";
        SqlParameterSource paramSource = new MapSqlParameterSource()
                .addValue("name", request.name())
                .addValue("address", request.address())
                .addValue("phone", request.phone())
                .addValue("id", id);
        return template.update(sql, paramSource) > 0;
    }

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM customers WHERE id = :id";
        SqlParameterSource paramSource =
                new MapSqlParameterSource("id", id);
        return template.update(sql, paramSource) > 0;
    }

    @Override
    public Optional<Customer> getLastEntity() {
        String sql = "SELECT * FROM customers " +
                "ORDER BY id DESC LIMIT 1";
        SqlParameterSource paramSource =
                new MapSqlParameterSource();
        Optional<Customer> optional;
        try {
            optional = Optional.ofNullable(template
                    .queryForObject(sql, paramSource, new CustomerRowMapper()));
        } catch (Exception e) {
            optional = Optional.empty();
        }
        return optional;
    }

    @Override
    public Optional<List<Customer>> fetchByName(String name) {
        String sql = "SELECT * FROM customers WHERE name = :name";
        SqlParameterSource paramSource =
                new MapSqlParameterSource("name", name);
        Optional<List<Customer>> optional;
        try {
            optional = Optional.of(template
                    .query(sql,  paramSource, new CustomerRowMapper()));
        } catch (Exception e) {
            optional = Optional.empty();
        }
        return optional;
    }

    @Override
    public Optional<List<Customer>> fetchAllOrderBy(String orderBy) {
        String sql = "SELECT * FROM customers ORDER BY " + orderBy;
        Optional<List<Customer>> optional;
        try {
            optional = Optional.of(template
                    .query(sql, new CustomerRowMapper()));
        } catch (Exception ex) {
            optional = Optional.empty();
        }
        return optional;
    }

}
