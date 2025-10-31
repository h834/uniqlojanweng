package ek;

import ek.t;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERDestinationBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c extends t {

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final t.a f13027c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f13028d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f13029e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(@NotNull t.a dest) {
        super(dest);
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.f13027c = dest;
        String str = dest.f13206a;
        this.f13028d = str == null ? "" : str;
        String str2 = dest.f13211f;
        this.f13029e = str2 != null ? str2 : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && Intrinsics.a(this.f13027c, ((c) obj).f13027c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13027c.hashCode();
    }

    @NotNull
    public final String toString() {
        return "AppDestination(dest=" + this.f13027c + ")";
    }
}
