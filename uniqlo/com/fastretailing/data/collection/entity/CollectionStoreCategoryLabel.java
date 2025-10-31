package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionStoreCategoryLabel.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionStoreCategoryLabel {

    @b("name")
    private final String name;

    public CollectionStoreCategoryLabel(String str) {
        this.name = str;
    }

    public static /* synthetic */ CollectionStoreCategoryLabel copy$default(CollectionStoreCategoryLabel collectionStoreCategoryLabel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = collectionStoreCategoryLabel.name;
        }
        return collectionStoreCategoryLabel.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    @NotNull
    public final CollectionStoreCategoryLabel copy(String str) {
        return new CollectionStoreCategoryLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CollectionStoreCategoryLabel) && Intrinsics.a(this.name, ((CollectionStoreCategoryLabel) obj).name)) {
            return true;
        }
        return false;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("CollectionStoreCategoryLabel(name="), this.name, ')');
    }
}
