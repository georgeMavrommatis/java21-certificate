package test.jsonVersion;

import java.io.IOException;

public class VersionedJsonMapper {
    boolean var = "xyz".charAt(0) == -1;
    void foo() throws IOException {
       boolean var = "xyz".charAt(0) == -1;
   }
    /* private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T deserializeWithVersionCheck(String json, Class<T> clazz) throws Exception {
        // Step 1: Read tree to get JSON version
        JsonNode root = mapper.readTree(json);
        JsonNode versionNode = root.get("version");

        if (versionNode == null) {
            throw new IllegalArgumentException("Missing 'version' field in JSON");
        }

        int test.jsonVersion = versionNode.asInt();

        // Step 2: Get expected version from class annotation
        JsonModelVersion modelVersion = clazz.getAnnotation(JsonModelVersion.class);
        if (modelVersion == null) {
            throw new IllegalStateException("Class " + clazz.getSimpleName() + " is missing @JsonModelVersion");
        }

        int expectedVersion = modelVersion.value();

        // Step 3: Compare and throw if incompatible
        if (test.jsonVersion != expectedVersion) {
            throw new IllegalArgumentException("Version mismatch: JSON version = " + test.jsonVersion +
                    ", expected = " + expectedVersion);
        }

        // Step 4: Safe to deserialize
        return mapper.treeToValue(root, clazz);
    }*/
}
