package com.fastretailing.data.storebasket.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreInfoEntity {

    @b("g1ImsStoreId6")
    @NotNull
    private final String g1ImsStoreId6;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8171id;

    @b("name")
    @NotNull
    private final String name;

    public StoreInfoEntity(int i10, @NotNull String name, @NotNull String g1ImsStoreId6) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        this.f8171id = i10;
        this.name = name;
        this.g1ImsStoreId6 = g1ImsStoreId6;
    }

    public static /* synthetic */ StoreInfoEntity copy$default(StoreInfoEntity storeInfoEntity, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = storeInfoEntity.f8171id;
        }
        if ((i11 & 2) != 0) {
            str = storeInfoEntity.name;
        }
        if ((i11 & 4) != 0) {
            str2 = storeInfoEntity.g1ImsStoreId6;
        }
        return storeInfoEntity.copy(i10, str, str2);
    }

    public final int component1() {
        return this.f8171id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.g1ImsStoreId6;
    }

    @NotNull
    public final StoreInfoEntity copy(int i10, @NotNull String name, @NotNull String g1ImsStoreId6) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        return new StoreInfoEntity(i10, name, g1ImsStoreId6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreInfoEntity)) {
            return false;
        }
        StoreInfoEntity storeInfoEntity = (StoreInfoEntity) obj;
        if (this.f8171id == storeInfoEntity.f8171id && Intrinsics.a(this.name, storeInfoEntity.name) && Intrinsics.a(this.g1ImsStoreId6, storeInfoEntity.g1ImsStoreId6)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getG1ImsStoreId6() {
        return this.g1ImsStoreId6;
    }

    public final int getId() {
        return this.f8171id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.g1ImsStoreId6.hashCode() + a.d(this.name, Integer.hashCode(this.f8171id) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreInfoEntity(id=");
        sb2.append(this.f8171id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", g1ImsStoreId6=");
        return androidx.activity.b.h(sb2, this.g1ImsStoreId6, ')');
    }
}
