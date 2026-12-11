/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.searchengine.data.access;

import com.searchengine.logic.Document;
import java.util.List;
import javax.sql.DataSource;

/**
 *
 * @author nicoe
 */
public class DocumentJDBCTemplate implements DocumentDAO {

    private JdbcAccess jdbc;

    public void setDataSource(DataSource dataSource) {
        this.jdbc = new JdbcAccess(dataSource);
    }

    public void create(String title, String id) {
        String SQL = "insert into DOCUMENT (doc_title, doc_id) values (?, ?)";

        jdbc.update(SQL, title, id);
        System.out.println("Created Record Title = " + title + " Id = " + id);
        return;
    }

    public Document getDocument(String id) {
        String SQL = "select * from DOCUMENT where doc_id = ?";
        Document document = jdbc.queryOne(SQL, new DocumentRowMapper(), id);
        return document;
    }

    public List<Document> listDocuments() {
        String SQL = "select * from DOCUMENT";
        List<Document> documents = jdbc.query(SQL,
                new DocumentRowMapper());
        return documents;
    }

    public void delete(String id) {
        String SQL = "delete from DOCUMENT where doc_id = ?";
        jdbc.update(SQL, id);
        System.out.println("Deleted Record with ID = " + id);
        return;
    }

    public void update(String id, String title) {
        String SQL = "update DOCUMENT set doc_title = ? where doc_id = ?";
        jdbc.update(SQL, title, id);
        System.out.println("Updated Record with ID = " + id);
        return;
    }
}
