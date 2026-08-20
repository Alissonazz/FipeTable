package br.com.fipetable.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class DataConvert implements IDataConvert {

    private ObjectMapper mapper = new ObjectMapper();

    public <T> T obtainData(String json, Class<T> clas) {
        try {
            return mapper.readValue(json, clas);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public <T> List<T> obtainList(String json, Class<T> clas) {
        try {
            return mapper.readValue(
                    json,
                    mapper.getTypeFactory()
                            .constructCollectionType(List.class, clas)
            );
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

}
