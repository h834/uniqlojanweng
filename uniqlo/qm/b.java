package qm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FloormapEnabledStoresBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f28554a;

    /* renamed from: b, reason: collision with root package name */
    public final a f28555b;

    public b(boolean z10, a aVar) {
        this.f28554a = z10;
        this.f28555b = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f28554a == bVar.f28554a && Intrinsics.a(this.f28555b, bVar.f28555b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Boolean.hashCode(this.f28554a) * 31;
        a aVar = this.f28555b;
        if (aVar == null) {
            hashCode = 0;
        } else {
            hashCode = aVar.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public final String toString() {
        return "FloormapEnabledStoresBusinessModel(floormapEnabled=" + this.f28554a + ", floorMapEnabledStoreId=" + this.f28555b + ")";
    }
}
