package com.easy.javaarchitecturelearning.interview.collection;

import tools.jackson.databind.ObjectMapper;

import java.util.*;

public class JavaCollectionsLesson {

    public static void main(String[] args) {

        ObjectMapper objectMapper  = new ObjectMapper();

        JavaCollectionsLesson jc = new JavaCollectionsLesson();

        var result  = jc.learnHashset();

        System.out.println("HashSet: "+ objectMapper.writeValueAsString(jc.learnArrayList()));

        System.out.println("linkedHashSet: " + jc.learnLinkedHashSet());

        System.out.println("treeSet》〉》〉》: "+ jc.learnTreeSet());

        System.out.println("arrayList: "+ jc.learnArrayList());

        System.out.println("linkedList: "+jc.learnLinkedList());

        System.out.println("hashmap: "+ jc.learnHashMap());

        System.out.println("treemap: "+ jc.learnTreeMap());

        System.out.println("linkedhashmap:" + jc.learnLinkedHashMap());
    }

    /**
     *
     * **********************************************************Java Map Collection Learning ******************************************************************************
     * */

    public HashMap<Integer, String> learnHashMap(){
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(0, "python有好多的框架使用");
        hashMap.put(-1, "fastapi框架");
        hashMap.put(-2, "Django");
        hashMap.put(-3, "flask");
        return hashMap;
    }


    public TreeMap<String,String> learnTreeMap(){
        TreeMap<String,String> treeMap = new TreeMap<>();
        treeMap.putAll(Map.of("python构建工具","conda,uv,pip","python常用版本","python3.11, python3.13"
//                "common python versions","python3.11, python3.13"
//        ,"common python versions","python3.11, python3.13"
//        ,"common python versions","python3.11, python3.13"
//        ,"common python versions","python3.11, python3.13"
        ));
//        treeMap.subMap("python build tools","common python versions");
        return treeMap;
    }
    public LinkedHashMap<Integer, String> learnLinkedHashMap(){
        LinkedHashMap<Integer, String> linkedHashMap  = new LinkedHashMap();
        linkedHashMap.put(-1, "LoRA");
        linkedHashMap.put(0, "QLoRA");
        linkedHashMap.put(1, "PiSSA");
//        linkedHashMap.reversed();
        linkedHashMap.remove(-1);
        linkedHashMap.putFirst(2, "AdaLoRA");
        return linkedHashMap;
    }

    /**
     *
     * **********************************************************Java List Collection Learning ******************************************************************************
     * */

    /**
     * ArrayList
     *
     * */
    public ArrayList<String> learnArrayList(){
        ArrayList<String> arrayList = new ArrayList<>(List.of("五种分词切割方式", "1.按照语义分割", "2.分块切割", "3.递归切割", "4.大模型切割", "5.文档结构分割"));
        arrayList.add("嵌入模型：embedding-text-v1,embedding-text-v2, embedding-text-v3");
        arrayList.add("rerank模型");
        arrayList.removeIf(x->x.contains("rerank"));
        return arrayList;
    }

    /**
     * linkedList
     * */

    public LinkedList<String> learnLinkedList(){
        LinkedList<String> linkedList  = new LinkedList<>();
        linkedList.add("lager language model");
        linkedList.add("COT : 思维链");
        linkedList.add("TOT: 思维树");

        linkedList.addFirst("GOT: 思维图");
        linkedList.addLast("transformer架构 decode-only");
        linkedList.addAll(List.of("python","pytorch","tensorFlow"));
        return linkedList;

    }
    /**
     *
     * **********************************************************Java Set Collection Learning ******************************************************************************
     * */
    /**
     * HashSet: unordered
     * */
    public HashSet<String> learnHashset(){
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("test");
        hashSet.add("environment");
        hashSet.add("pytorch");
        hashSet.add("llm");
        hashSet.remove("test");
        hashSet.removeIf(x->x.contains("pytorch"));
        hashSet.addAll(List.of("gemini3","claude","deepseek","Qwen","openai","grok","minimax","glm","zhipu","manus"));
        return hashSet;
    }
    /**
     * LinkedHashSet: ordered
     * */
    public LinkedHashSet<String> learnLinkedHashSet(){
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("LangChain");
        linkedHashSet.add("LangGraph");
        linkedHashSet.add("LlamaIndex");
        linkedHashSet.addLast("LangServe");
        linkedHashSet.addFirst("vector data");
        linkedHashSet.reversed();
        return linkedHashSet;
    }
    /**
     * TreeSet sorting: sortable (ordered by natural ordering of elements, e.g., a-z, 1-9).
     * */
    public TreeSet<String> learnTreeSet(){
        TreeSet<String> treeSet = new TreeSet<>();
        treeSet.add("milvus");
        treeSet.add("faiss");
        treeSet.add("faiss");
        treeSet.add("faiss");
        treeSet.add("faiss");
        treeSet.add("faiss");
        treeSet.add("chroma");
        treeSet.add("postgresql");
        return treeSet;
    }
}
