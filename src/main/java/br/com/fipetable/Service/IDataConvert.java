package br.com.fipetable.Service;

import java.util.List;

public interface IDataConvert {
    <T> T obtainData(String json, Class<T> clas);

    <T> List<T> obtainList(String json, Class<T> clas);
}
