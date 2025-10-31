package com.fastretailing.data.keyword.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestion.kt */
@Metadata
/* loaded from: classes.dex */
public final class KeywordSuggestion {

    @b("score")
    private final double score;

    @b("text")
    @NotNull
    private final String text;

    @b("type")
    @NotNull
    private final String type;

    public KeywordSuggestion(@NotNull String text, double d5, @NotNull String type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        this.text = text;
        this.score = d5;
        this.type = type;
    }

    public static /* synthetic */ KeywordSuggestion copy$default(KeywordSuggestion keywordSuggestion, String str, double d5, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = keywordSuggestion.text;
        }
        if ((i10 & 2) != 0) {
            d5 = keywordSuggestion.score;
        }
        if ((i10 & 4) != 0) {
            str2 = keywordSuggestion.type;
        }
        return keywordSuggestion.copy(str, d5, str2);
    }

    @NotNull
    public final String component1() {
        return this.text;
    }

    public final double component2() {
        return this.score;
    }

    @NotNull
    public final String component3() {
        return this.type;
    }

    @NotNull
    public final KeywordSuggestion copy(@NotNull String text, double d5, @NotNull String type) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(type, "type");
        return new KeywordSuggestion(text, d5, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordSuggestion)) {
            return false;
        }
        KeywordSuggestion keywordSuggestion = (KeywordSuggestion) obj;
        if (Intrinsics.a(this.text, keywordSuggestion.text) && Double.compare(this.score, keywordSuggestion.score) == 0 && Intrinsics.a(this.type, keywordSuggestion.type)) {
            return true;
        }
        return false;
    }

    public final double getScore() {
        return this.score;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + ((Double.hashCode(this.score) + (this.text.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeywordSuggestion(text=");
        sb2.append(this.text);
        sb2.append(", score=");
        sb2.append(this.score);
        sb2.append(", type=");
        return androidx.activity.b.h(sb2, this.type, ')');
    }
}
