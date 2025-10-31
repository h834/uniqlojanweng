package fh;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionEvent.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f13944a;

    /* renamed from: b, reason: collision with root package name */
    public final int f13945b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13946c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f13947d;

    public r(int i10, int i11, @NotNull String processName, boolean z10) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.f13944a = processName;
        this.f13945b = i10;
        this.f13946c = i11;
        this.f13947d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Intrinsics.a(this.f13944a, rVar.f13944a) && this.f13945b == rVar.f13945b && this.f13946c == rVar.f13946c && this.f13947d == rVar.f13947d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int c10 = ag.x.c(this.f13946c, ag.x.c(this.f13945b, this.f13944a.hashCode() * 31, 31), 31);
        boolean z10 = this.f13947d;
        int i10 = z10;
        if (z10 != 0) {
            i10 = 1;
        }
        return c10 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProcessDetails(processName=");
        sb2.append(this.f13944a);
        sb2.append(", pid=");
        sb2.append(this.f13945b);
        sb2.append(", importance=");
        sb2.append(this.f13946c);
        sb2.append(", isDefaultProcess=");
        return a0.f.l(sb2, this.f13947d, ')');
    }
}
