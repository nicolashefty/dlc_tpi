package com.searchengine.data.access;

import java.sql.Connection;
import java.sql.Statement;
import org.junit.Test;
import org.sqlite.SQLiteDataSource;

import static org.junit.Assert.*;

public class SqliteDaoTest {
    @Test
    public void storesDocumentsAndPostings() throws Exception {
        SQLiteDataSource dataSource = new SQLiteDataSource();
        dataSource.setUrl("jdbc:sqlite:file:dao-test?mode=memory&cache=shared");
        try (Connection keeper = dataSource.getConnection(); Statement setup = keeper.createStatement()) {
            setup.execute("CREATE TABLE DOCUMENT (doc_id TEXT PRIMARY KEY, doc_title TEXT NOT NULL)");
            setup.execute("CREATE TABLE POSTING (doc_id TEXT, term TEXT, term_freq INTEGER, PRIMARY KEY (doc_id, term))");

            DocumentJDBCTemplate documents = new DocumentJDBCTemplate();
            documents.setDataSource(dataSource);
            documents.create("First title", "doc1");
            documents.update("doc1", "Revised title");
            assertEquals("Revised title", documents.getDocument("doc1").getTitle());
            assertEquals("doc1", documents.listDocuments().get(0).getId());

            PostingJDBCTemplate postings = new PostingJDBCTemplate();
            postings.setDataSource(dataSource);
            postings.create("doc1", "term", 1);
            postings.update("doc1", "term", 2);
            assertEquals(Integer.valueOf(2), postings.getPosting("term", "doc1").getTermFreq());
            assertEquals("doc1", postings.listPostings().get(0).getDocumentId());

            postings.delete("term", "doc1");
            documents.delete("doc1");
            assertTrue(postings.listPostings().isEmpty());
            assertTrue(documents.listDocuments().isEmpty());
        }
    }
}
