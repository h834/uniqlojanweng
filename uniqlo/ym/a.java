package ym;

import java.util.List;
import kh.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: ExternalAppLinksBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @b("appLinks")
    @NotNull
    private List<String> f37611a;

    /* renamed from: b, reason: collision with root package name */
    @b("bankLinks")
    @NotNull
    private List<String> f37612b;

    public a() {
        this(null);
    }

    @NotNull
    public final List<String> a() {
        return this.f37611a;
    }

    @NotNull
    public final List<String> b() {
        return this.f37612b;
    }

    public final void c(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f37611a = list;
    }

    public final void d(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f37612b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f37611a, aVar.f37611a) && Intrinsics.a(this.f37612b, aVar.f37612b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f37612b.hashCode() + (this.f37611a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "ExternalAppLinksBusinessModel(appLinks=" + this.f37611a + ", bankLinks=" + this.f37612b + ")";
    }

    public a(Object obj) {
        b0 bankLinks = b0.f39229a;
        Intrinsics.checkNotNullParameter(bankLinks, "appLinks");
        Intrinsics.checkNotNullParameter(bankLinks, "bankLinks");
        this.f37611a = bankLinks;
        this.f37612b = bankLinks;
    }
}
