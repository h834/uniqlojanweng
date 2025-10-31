package com.fastretailing.data.store.entity.local;

import androidx.activity.b;
import io.objectbox.annotation.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class StoreCache {

    @NotNull
    private final String data;

    /* renamed from: id, reason: collision with root package name */
    private long f8161id;

    public StoreCache(long j10, @NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f8161id = j10;
        this.data = data;
    }

    @NotNull
    public final String a() {
        return this.data;
    }

    public final long b() {
        return this.f8161id;
    }

    public final void c(long j10) {
        this.f8161id = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreCache)) {
            return false;
        }
        StoreCache storeCache = (StoreCache) obj;
        if (this.f8161id == storeCache.f8161id && Intrinsics.a(this.data, storeCache.data)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.data.hashCode() + (Long.hashCode(this.f8161id) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreCache(id=");
        sb2.append(this.f8161id);
        sb2.append(", data=");
        return b.h(sb2, this.data, ')');
    }

    public /* synthetic */ StoreCache(long j10, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, str);
    }
}
