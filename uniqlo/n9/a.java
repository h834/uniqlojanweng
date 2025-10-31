package n9;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import org.jetbrains.annotations.NotNull;
import vt.a;

/* compiled from: Account.kt */
/* loaded from: classes.dex */
public abstract class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f24299a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24300b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f24301c;

    /* renamed from: d, reason: collision with root package name */
    public final String f24302d;

    /* renamed from: e, reason: collision with root package name */
    public final String f24303e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final v9.a f24304f;

    /* renamed from: i, reason: collision with root package name */
    public final String f24305i;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f24306p;

    public a(@NotNull c type, String str, boolean z10, String str2, String str3, @NotNull v9.a cardBrand, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(cardBrand, "cardBrand");
        this.f24299a = type;
        this.f24300b = str;
        this.f24301c = z10;
        this.f24302d = str2;
        this.f24303e = str3;
        this.f24304f = cardBrand;
        this.f24305i = str4;
        this.f24306p = bool;
    }

    @NotNull
    public final String a() {
        boolean z10;
        String str = this.f24305i;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            str = "";
        } else if (str.length() > 8) {
            str = r.N(str, kotlin.ranges.f.c(str.length() - 8, str.length()));
        }
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder o10 = a0.f.o("getShortNumber : ", str, " , is ");
        o10.append(this.f24299a);
        c0488a.a(o10.toString(), new Object[0]);
        return str;
    }
}
