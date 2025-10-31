package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.m;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h extends m {

    /* renamed from: c, reason: collision with root package name */
    public final String f30943c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final m.a f30944d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f30945e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f30946f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, @NotNull m.a dest) {
        super(dest);
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.f30943c = str;
        this.f30944d = dest;
        String str2 = dest.f31006a;
        this.f30945e = str2 == null ? "" : str2;
        String str3 = dest.f31011f;
        this.f30946f = str3 != null ? str3 : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f30943c, hVar.f30943c) && Intrinsics.a(this.f30944d, hVar.f30944d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        String str = this.f30943c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.f30944d.hashCode() + (hashCode * 31);
    }

    @NotNull
    public final String toString() {
        return "CategoryDestination(label=" + this.f30943c + ", dest=" + this.f30944d + ")";
    }
}
