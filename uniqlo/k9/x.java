package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PromotionResult.kt */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("url")
    @NotNull
    private final String f20734a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("width")
    private final int f20735b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("height")
    private final int f20736c;

    @NotNull
    public final String a() {
        return this.f20734a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (Intrinsics.a(this.f20734a, xVar.f20734a) && this.f20735b == xVar.f20735b && this.f20736c == xVar.f20736c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f20736c) + ag.x.c(this.f20735b, this.f20734a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PromotionImage(url=");
        sb2.append(this.f20734a);
        sb2.append(", width=");
        sb2.append(this.f20735b);
        sb2.append(", height=");
        return androidx.activity.b.g(sb2, this.f20736c, ')');
    }
}
