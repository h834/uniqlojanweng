package qm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: FloormapEnabledStoresBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("floorMapEnabledStoreId")
    @NotNull
    private List<String> f28553a;

    public a() {
        b0 storeList = b0.f39229a;
        Intrinsics.checkNotNullParameter(storeList, "storeList");
        this.f28553a = storeList;
    }

    @NotNull
    public final List<String> a() {
        return this.f28553a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f28553a, ((a) obj).f28553a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f28553a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "FloormapEnabledStores(storeList=" + this.f28553a + ")";
    }
}
