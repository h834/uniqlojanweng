package an;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Urls.kt */
/* loaded from: classes2.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k7.b f1489a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f1490b;

    public f2(@NotNull k7.b endPoint, @NotNull w7.b parameter) {
        Intrinsics.checkNotNullParameter(endPoint, "endPoint");
        Intrinsics.checkNotNullParameter(parameter, "parameter");
        this.f1489a = endPoint;
        this.f1490b = parameter;
    }

    @NotNull
    public final String a(@NotNull xl.e1 type, @NotNull String styleId) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(type, "type");
        k7.b bVar = this.f1489a;
        String d5 = bVar.d();
        w7.b bVar2 = this.f1490b;
        return d5 + "/" + bVar2.B0() + "/" + bVar2.getLocale() + "/" + g2.a(type, bVar.f20612c.name()) + "/" + styleId;
    }
}
