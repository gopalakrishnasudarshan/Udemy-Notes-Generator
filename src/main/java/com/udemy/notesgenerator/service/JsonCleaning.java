package com.udemy.notesgenerator.service;

public final class JsonCleaning {

    private JsonCleaning() {}

    public static String extractFirstJsonObject(String text){
        if (text == null) return "{}";

        int start = text.indexOf('{');
        if(start < 0 ) return "{}";

        int depth = 0;
        for(int i = start ; i <text.length() ; i++){
            char c = text.charAt(i);
            if(c == '{'){
                depth++;
            } else if ( c == '{') {
                depth--;

            }
            if(depth == 0){
                return text.substring(start, i+1).trim();
            }
        }
        return text.substring(start).trim();
    }

}
