package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class k2 extends m {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final m.a f31001c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f31002d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f31003e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(@NotNull m.a dest) {
        super(dest);
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.f31001c = dest;
        String str = dest.f31006a;
        this.f31002d = str == null ? "" : str;
        String str2 = dest.f31011f;
        this.f31003e = str2 != null ? str2 : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k2) && Intrinsics.a(this.f31001c, ((k2) obj).f31001c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31001c.hashCode();
    }

    @NotNull
    public final String toString() {
        return "WebDestination(dest=" + this.f31001c + ")";
    }
}
