package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeywordSuggestionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CategoryResult {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final Integer f8003id;

    @b("l1CategoryId")
    private final Integer l1CategoryId;

    @b("l1CategoryName")
    private final String l1CategoryName;

    @b("l2CategoryId")
    private final Integer l2CategoryId;

    @b("l2CategoryName")
    private final String l2CategoryName;

    @b("title")
    private final String title;

    public CategoryResult(String str, Integer num, String str2, Integer num2, String str3, Integer num3) {
        this.title = str;
        this.f8003id = num;
        this.l1CategoryName = str2;
        this.l1CategoryId = num2;
        this.l2CategoryName = str3;
        this.l2CategoryId = num3;
    }

    public static /* synthetic */ CategoryResult copy$default(CategoryResult categoryResult, String str, Integer num, String str2, Integer num2, String str3, Integer num3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = categoryResult.title;
        }
        if ((i10 & 2) != 0) {
            num = categoryResult.f8003id;
        }
        Integer num4 = num;
        if ((i10 & 4) != 0) {
            str2 = categoryResult.l1CategoryName;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            num2 = categoryResult.l1CategoryId;
        }
        Integer num5 = num2;
        if ((i10 & 16) != 0) {
            str3 = categoryResult.l2CategoryName;
        }
        String str5 = str3;
        if ((i10 & 32) != 0) {
            num3 = categoryResult.l2CategoryId;
        }
        return categoryResult.copy(str, num4, str4, num5, str5, num3);
    }

    public final String component1() {
        return this.title;
    }

    public final Integer component2() {
        return this.f8003id;
    }

    public final String component3() {
        return this.l1CategoryName;
    }

    public final Integer component4() {
        return this.l1CategoryId;
    }

    public final String component5() {
        return this.l2CategoryName;
    }

    public final Integer component6() {
        return this.l2CategoryId;
    }

    @NotNull
    public final CategoryResult copy(String str, Integer num, String str2, Integer num2, String str3, Integer num3) {
        return new CategoryResult(str, num, str2, num2, str3, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CategoryResult)) {
            return false;
        }
        CategoryResult categoryResult = (CategoryResult) obj;
        if (Intrinsics.a(this.title, categoryResult.title) && Intrinsics.a(this.f8003id, categoryResult.f8003id) && Intrinsics.a(this.l1CategoryName, categoryResult.l1CategoryName) && Intrinsics.a(this.l1CategoryId, categoryResult.l1CategoryId) && Intrinsics.a(this.l2CategoryName, categoryResult.l2CategoryName) && Intrinsics.a(this.l2CategoryId, categoryResult.l2CategoryId)) {
            return true;
        }
        return false;
    }

    public final Integer getId() {
        return this.f8003id;
    }

    public final Integer getL1CategoryId() {
        return this.l1CategoryId;
    }

    public final String getL1CategoryName() {
        return this.l1CategoryName;
    }

    public final Integer getL2CategoryId() {
        return this.l2CategoryId;
    }

    public final String getL2CategoryName() {
        return this.l2CategoryName;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.title;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.f8003id;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.l1CategoryName;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num2 = this.l1CategoryId;
        if (num2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.l2CategoryName;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num3 = this.l2CategoryId;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CategoryResult(title=");
        sb2.append(this.title);
        sb2.append(", id=");
        sb2.append(this.f8003id);
        sb2.append(", l1CategoryName=");
        sb2.append(this.l1CategoryName);
        sb2.append(", l1CategoryId=");
        sb2.append(this.l1CategoryId);
        sb2.append(", l2CategoryName=");
        sb2.append(this.l2CategoryName);
        sb2.append(", l2CategoryId=");
        return a.m(sb2, this.l2CategoryId, ')');
    }
}
