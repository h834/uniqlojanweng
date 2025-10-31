package kotlin;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Tuples.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Pair<A, B> implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final A f21784a;

    /* renamed from: b, reason: collision with root package name */
    public final B f21785b;

    public Pair(A a10, B b9) {
        this.f21784a = a10;
        this.f21785b = b9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        if (Intrinsics.a(this.f21784a, pair.f21784a) && Intrinsics.a(this.f21785b, pair.f21785b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        A a10 = this.f21784a;
        if (a10 == null) {
            hashCode = 0;
        } else {
            hashCode = a10.hashCode();
        }
        int i11 = hashCode * 31;
        B b9 = this.f21785b;
        if (b9 != null) {
            i10 = b9.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "(" + this.f21784a + ", " + this.f21785b + ')';
    }
}
