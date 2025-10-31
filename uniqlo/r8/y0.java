package r8;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRemoteV2.kt */
/* loaded from: classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final z0 f29476a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final w7.b f29477b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.a f29478c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final b1 f29479d;

    /* compiled from: ProductRemoteV2.kt */
    /* loaded from: classes.dex */
    public interface a {
    }

    public y0(@NotNull z0 productSpaApi, @NotNull w7.b apiParameter, @NotNull w7.a handler, @NotNull b1 productSpaApiV2) {
        Intrinsics.checkNotNullParameter(productSpaApi, "productSpaApi");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(productSpaApiV2, "productSpaApiV2");
        this.f29476a = productSpaApi;
        this.f29477b = apiParameter;
        this.f29478c = handler;
        this.f29479d = productSpaApiV2;
    }

    public static ir.h e(y0 y0Var, String productId, String gender, Integer num, Integer num2, String str, String str2, String unit, int i10, int i11, int i12) {
        String str3;
        int i13;
        String str4;
        String str5;
        String str6;
        String str7;
        if ((i12 & 256) != 0) {
            str3 = "sh_likes_7days:desc";
        } else {
            str3 = null;
        }
        if ((i12 & 512) != 0) {
            i13 = 0;
        } else {
            i13 = i11;
        }
        y0Var.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(unit, "unit");
        z0 z0Var = y0Var.f29476a;
        w7.b bVar = y0Var.f29477b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        if (kotlin.text.n.k(gender)) {
            str4 = null;
        } else {
            str4 = gender;
        }
        if (str != null) {
            if (kotlin.text.n.k(str)) {
                str7 = null;
            } else {
                str7 = str;
            }
            str5 = str7;
        } else {
            str5 = null;
        }
        if (str2 != null && !kotlin.text.n.k(str2)) {
            str6 = str2;
        } else {
            str6 = null;
        }
        return w7.s.f(z0Var.h(B0, locale, productId, str4, num, num2, str5, str6, unit, i10, str3, i13), y0Var.f29478c);
    }

    @NotNull
    public final ir.h a(@NotNull String productId, @NotNull String priceGroupSequence) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        z0 z0Var = this.f29476a;
        w7.b bVar = this.f29477b;
        return w7.s.f(z0Var.f(bVar.B0(), bVar.getLocale(), productId, priceGroupSequence, true, bVar.b(true)), this.f29478c);
    }

    @NotNull
    public final ir.h b(@NotNull String l3Id) {
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        w7.b bVar = this.f29477b;
        return w7.s.f(this.f29476a.g(bVar.B0(), bVar.getLocale(), l3Id, true), this.f29478c);
    }

    @NotNull
    public final ir.h c(@NotNull String productId, @NotNull String priceGroupSequence, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroupSequence, "priceGroupSequence");
        z0 z0Var = this.f29476a;
        w7.b bVar = this.f29477b;
        return w7.s.f(z0Var.k(bVar.B0(), bVar.getLocale(), productId, priceGroupSequence, str), this.f29478c);
    }

    @NotNull
    public final ir.h d(int i10, int i11, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        z0 z0Var = this.f29476a;
        w7.b bVar = this.f29477b;
        return w7.s.f(z0Var.m(bVar.B0(), bVar.getLocale(), productId, i10, i11), this.f29478c);
    }

    @NotNull
    public final ir.h f(int i10, int i11, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        b1 b1Var = this.f29479d;
        w7.b bVar = this.f29477b;
        return w7.s.f(b1Var.a(bVar.B0(), bVar.getLocale(), productId, i10, i11), this.f29478c);
    }

    @NotNull
    public final ir.h g(Integer num, Integer num2, String str, String str2, Boolean bool, Integer num3, String str3, Integer num4, Set set, Set set2, Set set3, String str4, Integer num5, String str5, String str6, String str7, String str8) {
        String str9;
        String str10;
        int i10;
        z0 z0Var = this.f29476a;
        w7.b bVar = this.f29477b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        String str11 = null;
        if (set != null) {
            str9 = w7.s.g(set);
        } else {
            str9 = null;
        }
        if (set3 != null) {
            str10 = w7.s.g(set3);
        } else {
            str10 = null;
        }
        if (set2 != null) {
            str11 = w7.s.g(set2);
        }
        String str12 = str11;
        if (num4 != null) {
            i10 = num4.intValue();
        } else {
            i10 = 0;
        }
        return w7.s.f(z0Var.a(B0, locale, str9, str10, str4, num, num2, num3, str, str2, str12, str5, str6, num5, null, Boolean.TRUE, str7, str8, null, i10, str3, bool), this.f29478c);
    }
}
