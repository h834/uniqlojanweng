package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13135a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13136b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13137c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final j0 f13138d;

    /* renamed from: e, reason: collision with root package name */
    public final List<o> f13139e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13140f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final t f13141i;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final yr.d f13142p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final yr.d f13143q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final yr.d f13144r;

    public n0(String str, String str2, String str3, @NotNull j0 imagePlusText, List list, String str4, @NotNull t destination, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(imagePlusText, "imagePlusText");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13135a = str;
        this.f13136b = str2;
        this.f13137c = str3;
        this.f13138d = imagePlusText;
        this.f13139e = list;
        this.f13140f = str4;
        this.f13141i = destination;
        this.f13142p = yr.e.a(new k0(this));
        this.f13143q = yr.e.a(new m0(this));
        this.f13144r = yr.e.a(new l0(this));
    }
}
