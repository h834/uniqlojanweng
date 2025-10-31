package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final b1 f30966a;

    public i2(b1 b1Var) {
        this.f30966a = b1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i2) && Intrinsics.a(this.f30966a, ((i2) obj).f30966a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        b1 b1Var = this.f30966a;
        if (b1Var == null) {
            return 0;
        }
        return b1Var.hashCode();
    }

    @NotNull
    public final String toString() {
        return "VideoImageDataER(media=" + this.f30966a + ")";
    }
}
