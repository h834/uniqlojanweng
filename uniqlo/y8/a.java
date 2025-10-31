package y8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreSelectionLocal.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36720a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36721b;

    /* renamed from: c, reason: collision with root package name */
    public final d f36722c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f36723d;

    public a(@NotNull String g1ImsStoreId6, String str, d dVar, Long l10) {
        Intrinsics.checkNotNullParameter(g1ImsStoreId6, "g1ImsStoreId6");
        this.f36720a = g1ImsStoreId6;
        this.f36721b = str;
        this.f36722c = dVar;
        this.f36723d = l10;
        g1ImsStoreId6.length();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f36720a, aVar.f36720a) && Intrinsics.a(this.f36721b, aVar.f36721b) && this.f36722c == aVar.f36722c && Intrinsics.a(this.f36723d, aVar.f36723d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f36720a.hashCode() * 31;
        int i10 = 0;
        String str = this.f36721b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        d dVar = this.f36722c;
        if (dVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Long l10 = this.f36723d;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "StoreSelection(g1ImsStoreId6=" + this.f36720a + ", storeDisplayName=" + this.f36721b + ", storeSelectionType=" + this.f36722c + ", lastUpdatedTime=" + this.f36723d + ')';
    }
}
