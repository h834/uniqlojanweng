package com.fastretailing.data.history.entity;

import a0.a;
import a2.p;
import ag.x;
import androidx.activity.b;
import io.objectbox.annotation.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistory.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class SearchHistory {
    private final Integer categoryId;
    private final String categoryName;
    private final Integer classId;
    private final String classKey;
    private final String className;
    private final int depth;
    private final Integer genderId;
    private final String genderKey;
    private final String genderName;

    /* renamed from: id, reason: collision with root package name */
    private long f7986id;

    @NotNull
    private final String keyword;
    private final long timestamp;

    @NotNull
    private SearchType type;
    private final String url;

    public SearchHistory(long j10, @NotNull SearchType type, @NotNull String keyword, String str, long j11, Integer num, String str2, Integer num2, String str3, Integer num3, String str4, int i10, String str5, String str6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        this.f7986id = j10;
        this.type = type;
        this.keyword = keyword;
        this.url = str;
        this.timestamp = j11;
        this.genderId = num;
        this.genderName = str2;
        this.classId = num2;
        this.className = str3;
        this.categoryId = num3;
        this.categoryName = str4;
        this.depth = i10;
        this.genderKey = str5;
        this.classKey = str6;
    }

    public static /* synthetic */ SearchHistory copy$default(SearchHistory searchHistory, long j10, SearchType searchType, String str, String str2, long j11, Integer num, String str3, Integer num2, String str4, Integer num3, String str5, int i10, String str6, String str7, int i11, Object obj) {
        long j12;
        SearchType searchType2;
        String str8;
        String str9;
        long j13;
        Integer num4;
        String str10;
        Integer num5;
        String str11;
        Integer num6;
        String str12;
        int i12;
        String str13;
        String str14;
        if ((i11 & 1) != 0) {
            j12 = searchHistory.f7986id;
        } else {
            j12 = j10;
        }
        if ((i11 & 2) != 0) {
            searchType2 = searchHistory.type;
        } else {
            searchType2 = searchType;
        }
        if ((i11 & 4) != 0) {
            str8 = searchHistory.keyword;
        } else {
            str8 = str;
        }
        if ((i11 & 8) != 0) {
            str9 = searchHistory.url;
        } else {
            str9 = str2;
        }
        if ((i11 & 16) != 0) {
            j13 = searchHistory.timestamp;
        } else {
            j13 = j11;
        }
        if ((i11 & 32) != 0) {
            num4 = searchHistory.genderId;
        } else {
            num4 = num;
        }
        if ((i11 & 64) != 0) {
            str10 = searchHistory.genderName;
        } else {
            str10 = str3;
        }
        if ((i11 & 128) != 0) {
            num5 = searchHistory.classId;
        } else {
            num5 = num2;
        }
        if ((i11 & 256) != 0) {
            str11 = searchHistory.className;
        } else {
            str11 = str4;
        }
        if ((i11 & 512) != 0) {
            num6 = searchHistory.categoryId;
        } else {
            num6 = num3;
        }
        if ((i11 & 1024) != 0) {
            str12 = searchHistory.categoryName;
        } else {
            str12 = str5;
        }
        if ((i11 & 2048) != 0) {
            i12 = searchHistory.depth;
        } else {
            i12 = i10;
        }
        int i13 = i12;
        if ((i11 & 4096) != 0) {
            str13 = searchHistory.genderKey;
        } else {
            str13 = str6;
        }
        if ((i11 & 8192) != 0) {
            str14 = searchHistory.classKey;
        } else {
            str14 = str7;
        }
        return searchHistory.copy(j12, searchType2, str8, str9, j13, num4, str10, num5, str11, num6, str12, i13, str13, str14);
    }

    public final long component1() {
        return this.f7986id;
    }

    public final Integer component10() {
        return this.categoryId;
    }

    public final String component11() {
        return this.categoryName;
    }

    public final int component12() {
        return this.depth;
    }

    public final String component13() {
        return this.genderKey;
    }

    public final String component14() {
        return this.classKey;
    }

    @NotNull
    public final SearchType component2() {
        return this.type;
    }

    @NotNull
    public final String component3() {
        return this.keyword;
    }

    public final String component4() {
        return this.url;
    }

    public final long component5() {
        return this.timestamp;
    }

    public final Integer component6() {
        return this.genderId;
    }

    public final String component7() {
        return this.genderName;
    }

    public final Integer component8() {
        return this.classId;
    }

    public final String component9() {
        return this.className;
    }

    @NotNull
    public final SearchHistory copy(long j10, @NotNull SearchType type, @NotNull String keyword, String str, long j11, Integer num, String str2, Integer num2, String str3, Integer num3, String str4, int i10, String str5, String str6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        return new SearchHistory(j10, type, keyword, str, j11, num, str2, num2, str3, num3, str4, i10, str5, str6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchHistory)) {
            return false;
        }
        SearchHistory searchHistory = (SearchHistory) obj;
        if (this.f7986id == searchHistory.f7986id && this.type == searchHistory.type && Intrinsics.a(this.keyword, searchHistory.keyword) && Intrinsics.a(this.url, searchHistory.url) && this.timestamp == searchHistory.timestamp && Intrinsics.a(this.genderId, searchHistory.genderId) && Intrinsics.a(this.genderName, searchHistory.genderName) && Intrinsics.a(this.classId, searchHistory.classId) && Intrinsics.a(this.className, searchHistory.className) && Intrinsics.a(this.categoryId, searchHistory.categoryId) && Intrinsics.a(this.categoryName, searchHistory.categoryName) && this.depth == searchHistory.depth && Intrinsics.a(this.genderKey, searchHistory.genderKey) && Intrinsics.a(this.classKey, searchHistory.classKey)) {
            return true;
        }
        return false;
    }

    public final Integer getCategoryId() {
        return this.categoryId;
    }

    public final String getCategoryName() {
        return this.categoryName;
    }

    public final Integer getClassId() {
        return this.classId;
    }

    public final String getClassKey() {
        return this.classKey;
    }

    public final String getClassName() {
        return this.className;
    }

    public final int getDepth() {
        return this.depth;
    }

    public final Integer getGenderId() {
        return this.genderId;
    }

    public final String getGenderKey() {
        return this.genderKey;
    }

    public final String getGenderName() {
        return this.genderName;
    }

    public final long getId() {
        return this.f7986id;
    }

    @NotNull
    public final String getKeyword() {
        return this.keyword;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final SearchType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int d5 = a.d(this.keyword, (this.type.hashCode() + (Long.hashCode(this.f7986id) * 31)) * 31, 31);
        String str = this.url;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int b9 = p.b(this.timestamp, (d5 + hashCode) * 31, 31);
        Integer num = this.genderId;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i11 = (b9 + hashCode2) * 31;
        String str2 = this.genderName;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Integer num2 = this.classId;
        if (num2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num2.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str3 = this.className;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        Integer num3 = this.categoryId;
        if (num3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num3.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str4 = this.categoryName;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int c10 = x.c(this.depth, (i15 + hashCode7) * 31, 31);
        String str5 = this.genderKey;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i16 = (c10 + hashCode8) * 31;
        String str6 = this.classKey;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i16 + i10;
    }

    public final boolean isSearchByKeyword() {
        if (this.type == SearchType.KEYWORD) {
            return true;
        }
        return false;
    }

    public final void setId(long j10) {
        this.f7986id = j10;
    }

    public final void setType(@NotNull SearchType searchType) {
        Intrinsics.checkNotNullParameter(searchType, "<set-?>");
        this.type = searchType;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchHistory(id=");
        sb2.append(this.f7986id);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", keyword=");
        sb2.append(this.keyword);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", timestamp=");
        sb2.append(this.timestamp);
        sb2.append(", genderId=");
        sb2.append(this.genderId);
        sb2.append(", genderName=");
        sb2.append(this.genderName);
        sb2.append(", classId=");
        sb2.append(this.classId);
        sb2.append(", className=");
        sb2.append(this.className);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", categoryName=");
        sb2.append(this.categoryName);
        sb2.append(", depth=");
        sb2.append(this.depth);
        sb2.append(", genderKey=");
        sb2.append(this.genderKey);
        sb2.append(", classKey=");
        return b.h(sb2, this.classKey, ')');
    }

    public /* synthetic */ SearchHistory(long j10, SearchType searchType, String str, String str2, long j11, Integer num, String str3, Integer num2, String str4, Integer num3, String str5, int i10, String str6, String str7, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0L : j10, searchType, (i11 & 4) != 0 ? "" : str, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? 0L : j11, (i11 & 32) != 0 ? null : num, (i11 & 64) != 0 ? null : str3, (i11 & 128) != 0 ? null : num2, (i11 & 256) != 0 ? null : str4, (i11 & 512) != 0 ? null : num3, (i11 & 1024) != 0 ? null : str5, (i11 & 2048) != 0 ? 0 : i10, (i11 & 4096) != 0 ? null : str6, (i11 & 8192) != 0 ? null : str7);
    }
}
