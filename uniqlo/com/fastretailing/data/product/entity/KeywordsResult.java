package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class KeywordsResult {

    @b("l1Category")
    private final String l1Category;

    @b("l1CategoryId")
    private final Integer l1CategoryId;

    @b("title")
    private final String title;

    public KeywordsResult(String str, Integer num, String str2) {
        this.title = str;
        this.l1CategoryId = num;
        this.l1Category = str2;
    }

    public static /* synthetic */ KeywordsResult copy$default(KeywordsResult keywordsResult, String str, Integer num, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = keywordsResult.title;
        }
        if ((i10 & 2) != 0) {
            num = keywordsResult.l1CategoryId;
        }
        if ((i10 & 4) != 0) {
            str2 = keywordsResult.l1Category;
        }
        return keywordsResult.copy(str, num, str2);
    }

    public final String component1() {
        return this.title;
    }

    public final Integer component2() {
        return this.l1CategoryId;
    }

    public final String component3() {
        return this.l1Category;
    }

    @NotNull
    public final KeywordsResult copy(String str, Integer num, String str2) {
        return new KeywordsResult(str, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeywordsResult)) {
            return false;
        }
        KeywordsResult keywordsResult = (KeywordsResult) obj;
        if (Intrinsics.a(this.title, keywordsResult.title) && Intrinsics.a(this.l1CategoryId, keywordsResult.l1CategoryId) && Intrinsics.a(this.l1Category, keywordsResult.l1Category)) {
            return true;
        }
        return false;
    }

    public final String getL1Category() {
        return this.l1Category;
    }

    public final Integer getL1CategoryId() {
        return this.l1CategoryId;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.title;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.l1CategoryId;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.l1Category;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeywordsResult(title=");
        sb2.append(this.title);
        sb2.append(", l1CategoryId=");
        sb2.append(this.l1CategoryId);
        sb2.append(", l1Category=");
        return androidx.activity.b.h(sb2, this.l1Category, ')');
    }
}
