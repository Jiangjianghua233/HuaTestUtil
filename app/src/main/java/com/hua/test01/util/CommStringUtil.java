package com.hua.test01.util;

public enum CommStringUtil {

    INSTANCE;

    //指定扩容尽可能大，减少扩容次数
    private StringBuffer buffer = new StringBuffer(100);

    public String bufferAppend(String... str) {
        // 避免 null 拼接为 "null"，可按需处理（此处忽略 null）
        if (str != null) {
            buffer.append(str);
        }

        // 3. 转换为 String 返回
        return buffer.toString();
    }


}
