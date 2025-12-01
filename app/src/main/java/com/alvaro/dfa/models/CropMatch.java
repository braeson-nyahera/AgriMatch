// CropMatch.java
package com.alvaro.dfa.models;

public class CropMatch {
    public String name;
    public int matchPercent;
    public int imageResId;

    public CropMatch(String name, int matchPercent, int imageResId) {
        this.name = name;
        this.matchPercent = matchPercent;
        this.imageResId = imageResId;
    }
}
