package com.fastretailing.data.collection.entity;

import a0.f;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionFlag.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionFlag {

    @b("code")
    private final String code;

    @b("description")
    private final String description;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f7975id;

    @b("name")
    private final String name;

    @b("representative")
    private final boolean representative;

    @b("type")
    private final String type;

    public CollectionFlag(String str, int i10, String str2, String str3, String str4, boolean z10) {
        this.code = str;
        this.f7975id = i10;
        this.name = str2;
        this.type = str3;
        this.description = str4;
        this.representative = z10;
    }

    public static /* synthetic */ CollectionFlag copy$default(CollectionFlag collectionFlag, String str, int i10, String str2, String str3, String str4, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = collectionFlag.code;
        }
        if ((i11 & 2) != 0) {
            i10 = collectionFlag.f7975id;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            str2 = collectionFlag.name;
        }
        String str5 = str2;
        if ((i11 & 8) != 0) {
            str3 = collectionFlag.type;
        }
        String str6 = str3;
        if ((i11 & 16) != 0) {
            str4 = collectionFlag.description;
        }
        String str7 = str4;
        if ((i11 & 32) != 0) {
            z10 = collectionFlag.representative;
        }
        return collectionFlag.copy(str, i12, str5, str6, str7, z10);
    }

    public final String component1() {
        return this.code;
    }

    public final int component2() {
        return this.f7975id;
    }

    public final String component3() {
        return this.name;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.description;
    }

    public final boolean component6() {
        return this.representative;
    }

    @NotNull
    public final CollectionFlag copy(String str, int i10, String str2, String str3, String str4, boolean z10) {
        return new CollectionFlag(str, i10, str2, str3, str4, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionFlag)) {
            return false;
        }
        CollectionFlag collectionFlag = (CollectionFlag) obj;
        if (Intrinsics.a(this.code, collectionFlag.code) && this.f7975id == collectionFlag.f7975id && Intrinsics.a(this.name, collectionFlag.name) && Intrinsics.a(this.type, collectionFlag.type) && Intrinsics.a(this.description, collectionFlag.description) && this.representative == collectionFlag.representative) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getId() {
        return this.f7975id;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean getRepresentative() {
        return this.representative;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.code;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = x.c(this.f7975id, hashCode * 31, 31);
        String str2 = this.name;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        String str3 = this.type;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.description;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return Boolean.hashCode(this.representative) + ((i12 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionFlag(code=");
        sb2.append(this.code);
        sb2.append(", id=");
        sb2.append(this.f7975id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", representative=");
        return f.l(sb2, this.representative, ')');
    }
}
