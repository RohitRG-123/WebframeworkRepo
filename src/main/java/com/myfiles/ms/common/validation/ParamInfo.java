package com.myfiles.ms.common.validation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Stores the information of a parameter used in Message.
 * 
 * This class can represent key-value pairs or lists of keys/values.
 * 
 * @author ROHAN
 */
public class ParamInfo implements Serializable {

    private static final long serialVersionUID = -3419650297382560317L;

    // Used to hold the value of the message
    private String value;

    // Used to hold the key of the message
    private String key;

    // Used to hold a list of keys (e.g., multiple field names)
    private List<String> keys = new ArrayList<>(1);

    // Used to hold constant values that won't be picked from the resource bundle
    private List<String> values = new ArrayList<>(1);

    // --- Constructors ---

    public ParamInfo() {
    }

    public ParamInfo(String key, String value) {
        this.key = key;
        this.value = value;
    }

    public ParamInfo(String value) {
        this.value = value;
    }

    public ParamInfo(List<String> values) {
        this.values = values;
    }

    // --- Getters and setters ---

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public List<String> getKeys() {
        return keys;
    }

    public void setKeys(List<String> keys) {
        this.keys = keys;
    }

    public List<String> getValues() {
        return values;
    }

    public void setValues(List<String> values) {
        this.values = values;
    }

    @Override
    public String toString() {
        return "ParamInfo [key=" + key + 
               ", value=" + value + 
               ", keys=" + keys + 
               ", values=" + values + "]";
    }
}
