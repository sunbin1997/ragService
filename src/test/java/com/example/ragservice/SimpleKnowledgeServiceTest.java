package com.example.ragservice;

import com.example.ragservice.infra.config.HisDocument1Config;
import com.example.ragservice.infra.config.HisDocument2Config;
import com.example.ragservice.infra.config.MlopsDocumentConfig;
import com.example.ragservice.infra.retriever.HisDocumentIRetriver1;
import com.example.ragservice.infra.retriever.HisDocumentIRetriver2;
import com.example.ragservice.infra.retriever.MlopsDocumentIRetriver;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimpleKnowledgeServiceTest {

    @Test
    public void testHisDocumentIRetriver1Initialization() {
        HisDocument1Config config = new HisDocument1Config();
        config.setStaticKey("12345");
        config.setTokenUrl("http://example.com/api/token");
        config.setRecallUrl("http://example.com/api/recall/his1");
        config.setSceneCode("HIS_SCENE");
        config.setAppId("HIS_APP");
        config.setTopN(10);

        HisDocumentIRetriver1 hisDocumentIRetriver1 = new HisDocumentIRetriver1(config);
        assertNotNull(hisDocumentIRetriver1);
        assertTrue(hisDocumentIRetriver1.getKnowledgeBaseName().equals("HisDocument1"));
    }

    @Test
    public void testHisDocumentIRetriver2Initialization() {
        HisDocument2Config config = new HisDocument2Config();
        config.setStaticKey("67890");
        config.setTokenUrl("http://example.com/api/token2");
        config.setRecallUrl("http://example.com/api/recall/his2");
        config.setSceneCode("HIS2_SCENE");
        config.setAppId("HIS2_APP");
        config.setTopN(10);

        HisDocumentIRetriver2 hisDocumentIRetriver2 = new HisDocumentIRetriver2(config);
        assertNotNull(hisDocumentIRetriver2);
        assertTrue(hisDocumentIRetriver2.getKnowledgeBaseName().equals("HisDocument2"));
    }

    @Test
    public void testMlopsDocumentIRetriverInitialization() {
        MlopsDocumentConfig config = new MlopsDocumentConfig();
        config.setStaticKey("mlops_key");
        config.setRecallUrl("http://example.com/api/recall/mlops");
        config.setKnowledgeBaseName("mlops_knowledge_base");
        config.setAlgorithm("cosine_similarity");
        config.setTopN(10);

        MlopsDocumentIRetriver mlopsDocumentIRetriver = new MlopsDocumentIRetriver(config);
        assertNotNull(mlopsDocumentIRetriver);
        assertTrue(mlopsDocumentIRetriver.getKnowledgeBaseName().equals("MlopsDocument"));
    }
}