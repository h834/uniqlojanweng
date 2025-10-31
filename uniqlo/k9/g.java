package k9;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankResult.kt */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("items")
    private List<e> f20683a = null;

    public final List<e> a() {
        return this.f20683a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof g) && Intrinsics.a(this.f20683a, ((g) obj).f20683a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        List<e> list = this.f20683a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public final String toString() {
        return ag.x.j(new StringBuilder("BankResult(banks="), this.f20683a, ')');
    }
}
