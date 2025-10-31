package wm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f34813a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final i f34814b;

    public e(@NotNull a allOptions, @NotNull i selectedOptions) {
        Intrinsics.checkNotNullParameter(allOptions, "allOptions");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        this.f34813a = allOptions;
        this.f34814b = selectedOptions;
    }

    @NotNull
    public static e a(@NotNull a allOptions, @NotNull i selectedOptions) {
        Intrinsics.checkNotNullParameter(allOptions, "allOptions");
        Intrinsics.checkNotNullParameter(selectedOptions, "selectedOptions");
        return new e(allOptions, selectedOptions);
    }

    public static /* synthetic */ e b(e eVar, i iVar, int i10) {
        a aVar;
        if ((i10 & 1) != 0) {
            aVar = eVar.f34813a;
        } else {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            iVar = eVar.f34814b;
        }
        eVar.getClass();
        return a(aVar, iVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f34813a, eVar.f34813a) && Intrinsics.a(this.f34814b, eVar.f34814b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34814b.hashCode() + (this.f34813a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "FilterState(allOptions=" + this.f34813a + ", selectedOptions=" + this.f34814b + ")";
    }
}
