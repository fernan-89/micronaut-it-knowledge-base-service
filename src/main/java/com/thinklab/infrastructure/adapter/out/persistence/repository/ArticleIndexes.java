package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.mongodb.client.model.IndexOptions;
import com.mongodb.client.model.Indexes;
import com.thinklab.kit.data.DeclaredIndexes;
import jakarta.inject.Singleton;
import org.bson.Document;

import java.util.List;

/**
 * The indexes of the collection, which the kit creates at startup (kit ADR-012). A version of an article exists once, there is one index
 * for each way the articles are looked for, and one of text for the search, where the title counts more than the body.
 */
@Singleton
public class ArticleIndexes implements DeclaredIndexes {

    @Override
    public String collection() {
        return ArticleMongoRepositoryAdapter.COLLECTION_NAME;
    }

    @Override
    public List<IndexModel> indexes() {
        return List.of(
                new IndexModel(Indexes.ascending("organisationId", "articleKey", "version"),
                        new IndexOptions().name("organisationId_1_articleKey_1_version_1").unique(true)),
                new IndexModel(Indexes.ascending("organisationId", "status"), new IndexOptions().name("organisationId_1_status_1")),
                new IndexModel(Indexes.ascending("organisationId", "relatedProblemIds"),
                        new IndexOptions().name("organisationId_1_relatedProblemIds_1")),
                new IndexModel(Indexes.ascending("organisationId", "relatedIncidentIds"),
                        new IndexOptions().name("organisationId_1_relatedIncidentIds_1")),
                new IndexModel(Indexes.ascending("organisationId", "keywords"), new IndexOptions().name("organisationId_1_keywords_1")),
                new IndexModel(Indexes.compoundIndex(Indexes.ascending("organisationId"), Indexes.text("title"), Indexes.text("body"), Indexes.text("keywords")),
                        new IndexOptions().name("organisationId_1_article_text")
                                .defaultLanguage("none").weights(new Document("title", 10).append("keywords", 5).append("body", 1))),
                ArticleMongoRepositoryAdapter.NEWEST_FIRST.index("organisationId"));
    }
}
