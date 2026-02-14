package com.android.example.wordlistsql;

/**
 * Data model for a single word entry.
 */
public class WordItem {
    private int mId;
    private String mWord;

    public WordItem() {
    }

    public int getId() {
        return mId;
    }

    public String getWord() {
        return mWord;
    }

    public void setId(int id) {
        mId = id;
    }

    public void setWord(String word) {
        mWord = word;
    }
}

