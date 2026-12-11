/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.searchengine.data.access;

import com.searchengine.logic.Posting;
import java.util.List;
import javax.sql.DataSource;

/**
 *
 * @author nicoe
 */
public class PostingJDBCTemplate {
    
    private JdbcAccess jdbc;

    public void setDataSource(DataSource dataSource) {
        this.jdbc = new JdbcAccess(dataSource);
    }

    public void create(String doc_id, String term, Integer term_freq) {
        String SQL = "insert into POSTING (doc_id, term, term_freq) values (?, ?, ?)";

        jdbc.update(SQL, doc_id, term, term_freq);
        System.out.println("Created Record Doc_id = " + doc_id + " term = " + term);
        return;
    }

    public Posting getPosting(String term, String doc_id) {
        String SQL = "select * from POSTING where doc_id = ? and term = ?";
        Posting posting = jdbc.queryOne(SQL, new PostingRowMapper(), doc_id, term);
        return posting;
    }

    public List<Posting> listPostings() {
        String SQL = "select * from POSTING";
        List<Posting> postings = jdbc.query(SQL,
                new PostingRowMapper());
        return postings;
    }

    public void delete(String term, String doc_id) {
        String SQL = "delete from POSTING where doc_id = ? and term = ?";
        jdbc.update(SQL, doc_id, term);
        System.out.println("Deleted Record with ID = " + doc_id + " term = "+ term);
        return;
    }

    public void update(String doc_id, String term, Integer term_freq) {
        String SQL = "update POSTING set term_freq = ? where doc_id = ? and term = ?";
        jdbc.update(SQL, term_freq, doc_id, term);
        System.out.println("Updated Record with ID = " + doc_id + " term = "+ term);
        return;
    }
}
