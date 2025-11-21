package com.lcwd.user.service.UserService.utility;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.secretsmanager.SecretsManagerClient;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueRequest;
import software.amazon.awssdk.services.secretsmanager.model.GetSecretValueResponse;
import software.amazon.awssdk.services.secretsmanager.model.ResourceNotFoundException;

import java.util.Map;

@Slf4j
@Component
public class AWSSecretsManagerUtils {

    @Autowired
    private SecretsManagerClient client;

    /**
     * Fetches the full secret value from AWS Secrets Manager.
     */
    public String getSecret(String secretName) throws Exception {
        GetSecretValueRequest request = GetSecretValueRequest.builder()
                .secretId(secretName)
                .build();

        try {
            GetSecretValueResponse response = client.getSecretValue(request);
            return response.secretString();
        } catch (ResourceNotFoundException e) {
            
            throw e;
        }
    }

    /**
     * Fetches a specific key from a JSON-formatted secret.
     */
    public String getSecretField(String secretName, String key) throws Exception {
        String secret = getSecret(secretName);
        if (secret == null) return null;

        ObjectMapper mapper = new ObjectMapper();
        Map<String, Object> map = mapper.readValue(secret, Map.class);
        return map.getOrDefault(key, "").toString();
    }
}
