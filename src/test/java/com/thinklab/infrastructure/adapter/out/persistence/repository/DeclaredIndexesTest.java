package com.thinklab.infrastructure.adapter.out.persistence.repository;

import com.mongodb.client.model.IndexModel;
import com.thinklab.kit.data.DeclaredIndexes;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Predicate;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Which indexes the service asks the kit for. That MongoDB creates and obeys them is proved in the integration suite. */
class DeclaredIndexesTest {

    private static List<String> names(DeclaredIndexes declared, Predicate<IndexModel> which) {
        return declared.indexes().stream().filter(which).map(index -> index.getOptions().getName()).toList();
    }

    @Test
    @DisplayName("article: every index keeps the name it has in the databases that already exist")
    void articleIndexes() {
        ArticleIndexes declared = new ArticleIndexes();

        assertEquals(ArticleMongoRepositoryAdapter.COLLECTION_NAME, declared.collection());
        assertEquals(List.of("organisationId_1_articleKey_1_version_1", "organisationId_1_status_1", "organisationId_1_relatedProblemIds_1", "organisationId_1_relatedIncidentIds_1", "organisationId_1_keywords_1", "organisationId_1_article_text", "organisationId_1_createdAt_-1__id_-1"), names(declared, index -> true));
        assertEquals(List.of("organisationId_1_articleKey_1_version_1"), names(declared, index -> index.getOptions().isUnique()));
        assertEquals(List.of("organisationId_1_article_text"), names(declared, index -> index.getOptions().getWeights() != null));
    }
}
