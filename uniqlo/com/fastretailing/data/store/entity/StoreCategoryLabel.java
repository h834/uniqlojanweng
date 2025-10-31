package com.fastretailing.data.store.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreCategoryLabel.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreCategoryLabel {

    @b("name")
    private final String name;

    public StoreCategoryLabel(String str) {
        this.name = str;
    }

    public static /* synthetic */ StoreCategoryLabel copy$default(StoreCategoryLabel storeCategoryLabel, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = storeCategoryLabel.name;
        }
        return storeCategoryLabel.copy(str);
    }

    public final String component1() {
        return this.name;
    }

    @NotNull
    public final StoreCategoryLabel copy(String str) {
        return new StoreCategoryLabel(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StoreCategoryLabel) && Intrinsics.a(this.name, ((StoreCategoryLabel) obj).name)) {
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
        return androidx.activity.b.h(new StringBuilder("StoreCategoryLabel(name="), this.name, ')');
    }
}
