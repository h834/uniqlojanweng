package hl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TickerBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f15988a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f15989b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f15990c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f15991d;

    public h(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        a0.a.t(str, "url", str2, "messageOne", str3, "gaCategory", str4, "gaLabel");
        this.f15988a = str;
        this.f15989b = str2;
        this.f15990c = str3;
        this.f15991d = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f15988a, hVar.f15988a) && Intrinsics.a(this.f15989b, hVar.f15989b) && Intrinsics.a(this.f15990c, hVar.f15990c) && Intrinsics.a(this.f15991d, hVar.f15991d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15991d.hashCode() + a0.a.d(this.f15990c, a0.a.d(this.f15989b, this.f15988a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TickerBusinessModel(url=");
        sb2.append(this.f15988a);
        sb2.append(", messageOne=");
        sb2.append(this.f15989b);
        sb2.append(", gaCategory=");
        sb2.append(this.f15990c);
        sb2.append(", gaLabel=");
        return a0.a.n(sb2, this.f15991d, ")");
    }
}
