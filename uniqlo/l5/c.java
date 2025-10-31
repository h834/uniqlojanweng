package l5;

import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkState.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f22178a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f22179b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f22180c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f22181d;

    public c(boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f22178a = z10;
        this.f22179b = z11;
        this.f22180c = z12;
        this.f22181d = z13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f22178a == cVar.f22178a && this.f22179b == cVar.f22179b && this.f22180c == cVar.f22180c && this.f22181d == cVar.f22181d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int i10 = 1;
        boolean z10 = this.f22178a;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        int i12 = i11 * 31;
        boolean z11 = this.f22179b;
        int i13 = z11;
        if (z11 != 0) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z12 = this.f22180c;
        int i15 = z12;
        if (z12 != 0) {
            i15 = 1;
        }
        int i16 = (i14 + i15) * 31;
        boolean z13 = this.f22181d;
        if (!z13) {
            i10 = z13 ? 1 : 0;
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkState(isConnected=");
        sb2.append(this.f22178a);
        sb2.append(", isValidated=");
        sb2.append(this.f22179b);
        sb2.append(", isMetered=");
        sb2.append(this.f22180c);
        sb2.append(", isNotRoaming=");
        return a0.f.l(sb2, this.f22181d, ')');
    }
}
