package qm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreAreaBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final List<e> f28558a;

    /* renamed from: b, reason: collision with root package name */
    public final List<e> f28559b;

    public d(ArrayList arrayList) {
        this.f28558a = arrayList;
        this.f28559b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && Intrinsics.a(this.f28558a, ((d) obj).f28558a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List<e> list = this.f28558a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("StoreAreaBusinessModel(_areas="), this.f28558a, ")");
    }
}
