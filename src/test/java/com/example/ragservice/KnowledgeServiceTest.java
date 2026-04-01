package com.example.ragservice;

import com.example.ragservice.domain.service.KnowledgeService;
import com.example.ragservice.infra.retriever.HisDocumentIRetriver1;
import com.example.ragservice.infra.retriever.HisDocumentIRetriver2;
import com.example.ragservice.infra.retriever.MlopsDocumentIRetriver;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = RagServiceApplication.class)
@TestPropertySource(locations = "classpath:application.yml")
public class KnowledgeServiceTest {

    @Autowired
    private HisDocumentIRetriver1 hisDocumentIRetriver1;

    @Autowired
    private HisDocumentIRetriver2 hisDocumentIRetriver2;

    @Autowired
    private MlopsDocumentIRetriver mlopsDocumentIRetriver;

    @Test
    public void testHisDocumentIRetriver1Initialization() {
        assertNotNull(hisDocumentIRetriver1);
        assertTrue(hisDocumentIRetriver1.getKnowledgeBaseName().equals("HisDocument1"));
    }

    @Test
    public void testHisDocumentIRetriver2Initialization() {
        assertNotNull(hisDocumentIRetriver2);
        assertTrue(hisDocumentIRetriver2.getKnowledgeBaseName().equals("HisDocument2"));
    }

    @Test
    public void testMlopsDocumentIRetriverInitialization() {
        assertNotNull(mlopsDocumentIRetriver);
        assertTrue(mlopsDocumentIRetriver.getKnowledgeBaseName().equals("MlopsDocument"));
    }

    @Test
    public void testAllKnowledgeServicesImplementInterface() {
        assertTrue(hisDocumentIRetriver1 instanceof KnowledgeService);
        assertTrue(hisDocumentIRetriver2 instanceof KnowledgeService);
        assertTrue(mlopsDocumentIRetriver instanceof KnowledgeService);
    }
}