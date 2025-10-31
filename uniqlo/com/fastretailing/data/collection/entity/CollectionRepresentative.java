package com.fastretailing.data.collection.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionRepresentative.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionRepresentative {

    @b("colorCode")
    private final String colorCode;

    @b("flags")
    private final List<CollectionFlag> flags;

    public CollectionRepresentative(String str, List<CollectionFlag> list) {
        this.colorCode = str;
        this.flags = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CollectionRepresentative copy$default(CollectionRepresentative collectionRepresentative, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = collectionRepresentative.colorCode;
        }
        if ((i10 & 2) != 0) {
            list = collectionRepresentative.flags;
        }
        return collectionRepresentative.copy(str, list);
    }

    public final String component1() {
        return this.colorCode;
    }

    public final List<CollectionFlag> component2() {
        return this.flags;
    }

    @NotNull
    public final CollectionRepresentative copy(String str, List<CollectionFlag> list) {
        return new CollectionRepresentative(str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionRepresentative)) {
            return false;
        }
        CollectionRepresentative collectionRepresentative = (CollectionRepresentative) obj;
        if (Intrinsics.a(this.colorCode, collectionRepresentative.colorCode) && Intrinsics.a(this.flags, collectionRepresentative.flags)) {
            return true;
        }
        return false;
    }

    public final String getColorCode() {
        return this.colorCode;
    }

    public final List<CollectionFlag> getFlags() {
        return this.flags;
    }

    public int hashCode() {
        int hashCode;
        String str = this.colorCode;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<CollectionFlag> list = this.flags;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionRepresentative(colorCode=");
        sb2.append(this.colorCode);
        sb2.append(", flags=");
        return x.j(sb2, this.flags, ')');
    }
}
