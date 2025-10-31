package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class x extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13264a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13265b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13266c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final fk.g f13267d;

    /* renamed from: e, reason: collision with root package name */
    public final List<o> f13268e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r f13269f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final t f13270i;

    public x(String str, String str2, String str3, @NotNull w headerType, @NotNull fk.g displayType, List list, @NotNull r contentCardER, @NotNull t destination) {
        Intrinsics.checkNotNullParameter(headerType, "headerType");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f13264a = str;
        this.f13265b = str2;
        this.f13266c = str3;
        this.f13267d = displayType;
        this.f13268e = list;
        this.f13269f = contentCardER;
        this.f13270i = destination;
    }
}
