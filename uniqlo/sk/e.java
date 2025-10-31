package sk;

import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f30903a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30904b;

    public e() {
        this(0, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f30903a == eVar.f30903a && this.f30904b == eVar.f30904b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f30904b) + (Boolean.hashCode(this.f30903a) * 31);
    }

    @NotNull
    public final String toString() {
        return "AutoPlay(isAutoPlay=" + this.f30903a + ", delay=" + this.f30904b + ")";
    }

    public e(int i10, boolean z10) {
        this.f30903a = z10;
        this.f30904b = i10;
    }
}
