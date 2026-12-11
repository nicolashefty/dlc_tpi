package com.searchengine.data.access;

import com.searchengine.logic.Document;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 *
 * @author nicoe
 */
public class DocumentRowMapper implements JdbcAccess.RowMapper<Document> {
   public Document mapRow(ResultSet rs, int rowNum) throws SQLException {
      Document document = new Document();
      document.setId(rs.getString("doc_id"));
      document.setTitle(rs.getString("doc_title"));
      return document;
   }  
}
