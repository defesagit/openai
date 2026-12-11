package com.defesasoft.openai.config;

import io.qdrant.client.QdrantClient;
import org.springframework.ai.chat.cache.semantic.SemanticCache;
import org.springframework.ai.chat.cache.semantic.SemanticCacheAdvisor;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.qdrant.QdrantVectorStore;
import org.springframework.ai.vectorstore.redis.cache.semantic.DefaultSemanticCache;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import redis.clients.jedis.RedisClient;

@Configuration
public class SemanticCacheConfig {
//    @Bean
//    RedisClient redisClient(
//        @Value("${spring.redis.host:localhost}") String redisHost,
//        @Value("${spring.redis.port:6379}") int redisPort) {
//        return RedisClient.builder().hostAndPort(redisHost, redisPort).build();
//    }

    @Bean("cacheVectorStore")
    VectorStore cacheVectorStore(QdrantClient qdrantClient, EmbeddingModel embeddingModel){
        return QdrantVectorStore.builder(qdrantClient, embeddingModel)
                .collectionName("defesasoft-semantic-cache")
                .initializeSchema(true)
                .build();
    }

    @Bean
    SemanticCache semanticCache(@Qualifier("cacheVectorStore") VectorStore vectorStore,
                                EmbeddingModel embeddingModel){
        return DefaultSemanticCache.builder()
                .vectorStore(vectorStore)
                .embeddingModel(embeddingModel)
                .similarityThreshold(0.8) // similaridad minima para considerar dos embeddings como similares
                .build();
    }


    /*@Bean
    public SemanticCache semanticCache(RedisClient redisClient, EmbeddingModel embeddingModel) {
        return DefaultSemanticCache.builder()
                .jedisClient(redisClient)
                .embeddingModel(embeddingModel)
                .similarityThreshold(0.8)
                .indexName("defesasoft-semantic-cache")
                .prefix("cache:")
                .build();
    }*/

    @Bean
    public SemanticCacheAdvisor semanticCacheAdvisor(SemanticCache semanticCache) {
        return SemanticCacheAdvisor.builder().cache(semanticCache).build();
    }
}