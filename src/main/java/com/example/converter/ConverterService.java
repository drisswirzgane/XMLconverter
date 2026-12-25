package com.example.converter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLMapper;
import org.springframework.stereotype.Service;

@Service
public class ConverterService {
    private final ObjectMapper json = new ObjectMapper();
    private final ObjectMapper yaml = new YAMLMapper();
    private final XmlMapper xml = new XmlMapper();

    public String convert(String input, String from, String to) throws Exception {
        JsonNode data = mapper(from).readTree(input);
        var writer = mapper(to).writerWithDefaultPrettyPrinter();
        if (to.equalsIgnoreCase("xml")) {
            writer = writer.withRootName("root");
        }
        return writer.writeValueAsString(data);
    }

    private ObjectMapper mapper(String type) {
        return switch (type.toLowerCase()) {
            case "json" -> json;
            case "yaml" -> yaml;
            case "xml" -> xml;
            default -> throw new IllegalArgumentException("Type must be json, yaml or xml");
        };
    }
}
