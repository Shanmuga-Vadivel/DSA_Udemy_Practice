package CodeSignal;

import java.util.*;

public class Solution {
    public static String[] solution(String[][] queries) {
        Map<String, Map<String, Entry>> db = new HashMap<>();
        List<String> result = new ArrayList<>();


        for (String[] q : queries) {
            String ops = q[0];
            switch (ops) {
                case "SET": {
                    int ts = Integer.parseInt(q[1]);
                    String key = q[2];
                    String field = String.valueOf(q[3]);
                    String value = String.valueOf(q[4]);
                    int ttl=Integer.parseInt(q[5]);

                    Entry e = new Entry(value, ts,ttl);
                    db.computeIfAbsent(key, k -> new HashMap<>()).put(field, e);
                    result.add("");
                    break;
                }
                case "GET": {
                    int ts = Integer.parseInt(q[1]);
                    String key = q[2];
                    String field = String.valueOf(q[3]);
                    Map<String, Entry> inner = db.get(key);
                    if (inner == null) {
                        result.add("");
                        break;
                    }
                    Entry entry = inner.get(field);
                    if(entry !=null && entry.expiryTime>ts) {
                        result.add(entry.value);
                    }else {
                        inner.remove(field);
                        if (inner.isEmpty()) {
                            db.remove(key);
                        }
                        result.add("");
                    }
                    break;
                }
                case "COMPARE_AND_SET": {
                    int ts = Integer.parseInt(q[1]);
                    String key = q[2];
                    String field = String.valueOf(q[3]);
                    String expectedValue = String.valueOf(q[4]);
                    String newValue = String.valueOf(q[5]);
                    int ttl = Integer.parseInt(q[6]);

                    Map<String, Entry> inner = db.get(key);
                    if (inner == null || !inner.containsKey(field)) {
                        result.add("false");
                        break;
                    }
                    Entry entry = inner.get(field);
                    if ((expectedValue.equals(entry.value)) && entry.expiryTime>ts) {
                        entry.value = newValue;
                        entry.expiryTime = ts+ttl;
                        result.add("true");
                        break;
                    } else if(entry.expiryTime<=ts){
                        inner.remove(field);
                        if (inner.isEmpty()){
                            db.remove(key);
                        }
                    }
                    result.add("false");
                    break;
                }
                case "COMPARE_AND_DELETE": {
                    int ts = Integer.parseInt(q[1]);
                    String key = q[2];
                    String field = String.valueOf(q[3]);
                    String expectedValue = String.valueOf(q[4]);
                    Map<String, Entry> inner = db.get(key);
                    if (inner == null || !inner.containsKey(field)) {
                        result.add("false");
                        break;
                    }
                    Entry entry = inner.get(field);
                    if ( expectedValue.equals(entry.value) && entry.expiryTime>ts) {
                        inner.remove(field);
                        if (inner.isEmpty()) {
                            db.remove(key);
                        }
                        result.add("true");
                        break;
                    }else if (entry.expiryTime<=ts){
                        inner.remove(field);
                        if (inner.isEmpty()){
                            db.remove(key);
                        }
                    }
                    result.add("false");
                    break;

                }
                case "SCAN": {
                    int ts = Integer.parseInt(q[1]);
                    String key = String.valueOf(q[2]);

                    Map<String, Entry> inner = db.get(key);
                    if (inner == null || inner.isEmpty()) {
                        result.add("");
                        break;
                    }

                    List<String> fields = new ArrayList<>();

                    Iterator<Map.Entry<String,Entry>> it = inner.entrySet().iterator();
                    while(it.hasNext()){
                        Map.Entry<String,Entry> entry = it.next();
                        if(entry.getValue().expiryTime<=ts){
                            it.remove();
                        }else {
                            fields.add(entry.getKey());
                        }
                    }
                    if (inner.isEmpty()) db.remove(key);
                    if (fields.isEmpty()) {
                        result.add("");
                        break;
                    }

                    Collections.sort(fields);

                    StringBuilder sb = new StringBuilder();
                    for (String field : fields) {
                        sb.append(field).append("(").append(inner.get(field).value).append("), ");
                    }
                    if(!sb.isEmpty()) {
                        sb.setLength(sb.length() - 2);
                    }
                    result.add(sb.toString());
                    break;
                }
                case "SCAN_BY_PREFIX": {
                    int ts = Integer.parseInt(q[1]);
                    String key = String.valueOf(q[2]);
                    String prefix = String.valueOf(q[3]);

                    Map<String, Entry> inner = db.get(key);
                    if (inner == null || inner.isEmpty()) {
                        result.add("");
                        break;
                    }

                    List<String> fields = new ArrayList<>();

                    Iterator<Map.Entry<String,Entry>> it = inner.entrySet().iterator();
                    while(it.hasNext()){
                        Map.Entry<String,Entry> entry = it.next();
                        if(entry.getValue().expiryTime<=ts){
                            it.remove();
                        }else if(entry.getKey().startsWith(prefix)){
                            fields.add(entry.getKey());
                        }
                    }
                    if (inner.isEmpty()) db.remove(key);

                    if (fields.isEmpty()) {
                        result.add("");
                        break;
                    }
                    Collections.sort(fields);

                    StringBuilder sb = new StringBuilder();
                    for (String field : fields) {
                        sb.append(field).append("(").append(inner.get(field).value).append("), ");
                    }

                    if(!sb.isEmpty()) {
                        sb.setLength(sb.length() - 2);
                    }
                    result.add(sb.toString());
                    break;
                }
                default:
                    break;
            }
        }
        return result.toArray(new String[0]);
    }

    static class Entry {
        String value;
        int timeStamp;
        int expiryTime;

        public Entry(String value, int timeStamp,int ttl) {
            this.value = value;
            this.timeStamp = timeStamp;
            this.expiryTime = timeStamp+ttl;
        }
    }
}

/*
Set- Key-Field-Value,Timestamp
We need a Hash Map to store Key-Value pair but since we have total of 4 values to be stored and
2 will be modified in later stage
We need Nested HashMap with Outermap and Innermap
2 values which needs modification can be stored like a data abstraction using separate class to store
later if any expirytime or time-to-live(ttl) or any values which needs to be stored and modified can be later added
to this helper class - So that code looks clean

Nested HashMap can be approached by creating separate InnerHashMaps and putting those into outer hashmap to avoid confusion

 */