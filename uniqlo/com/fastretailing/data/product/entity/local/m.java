package com.fastretailing.data.product.entity.local;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTagCache.kt */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f8133a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f8134b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f8135c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f8136d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f8137e;

    public m(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, Boolean bool) {
        a0.a.t(str, "group", str2, "tag", str3, "groupName", str4, "tagName");
        this.f8133a = str;
        this.f8134b = str2;
        this.f8135c = str3;
        this.f8136d = str4;
        this.f8137e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (Intrinsics.a(this.f8133a, mVar.f8133a) && Intrinsics.a(this.f8134b, mVar.f8134b) && Intrinsics.a(this.f8135c, mVar.f8135c) && Intrinsics.a(this.f8136d, mVar.f8136d) && Intrinsics.a(this.f8137e, mVar.f8137e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int d5 = a0.a.d(this.f8136d, a0.a.d(this.f8135c, a0.a.d(this.f8134b, this.f8133a.hashCode() * 31, 31), 31), 31);
        Boolean bool = this.f8137e;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "ProductTagCache(group=" + this.f8133a + ", tag=" + this.f8134b + ", groupName=" + this.f8135c + ", tagName=" + this.f8136d + ", display=" + this.f8137e + ')';
    }
}
