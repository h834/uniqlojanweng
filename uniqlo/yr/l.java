package yr;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tuples.kt */
/* loaded from: classes2.dex */
public final class l<A, B, C> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final A f37747a;

    /* renamed from: b, reason: collision with root package name */
    public final B f37748b;

    /* renamed from: c, reason: collision with root package name */
    public final C f37749c;

    public l(A a10, B b9, C c10) {
        this.f37747a = a10;
        this.f37748b = b9;
        this.f37749c = c10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f37747a, lVar.f37747a) && Intrinsics.a(this.f37748b, lVar.f37748b) && Intrinsics.a(this.f37749c, lVar.f37749c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        A a10 = this.f37747a;
        if (a10 == null) {
            hashCode = 0;
        } else {
            hashCode = a10.hashCode();
        }
        int i11 = hashCode * 31;
        B b9 = this.f37748b;
        if (b9 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = b9.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        C c10 = this.f37749c;
        if (c10 != null) {
            i10 = c10.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "(" + this.f37747a + ", " + this.f37748b + ", " + this.f37749c + ')';
    }
}
