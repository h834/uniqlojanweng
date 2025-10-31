package fj;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VectorTextViewParams.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Integer f13988a;

    /* renamed from: b, reason: collision with root package name */
    public Integer f13989b;

    /* renamed from: c, reason: collision with root package name */
    public Integer f13990c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f13991d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f13992e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f13993f;

    /* renamed from: g, reason: collision with root package name */
    public Drawable f13994g;
    public Drawable h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f13995i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final CharSequence f13996j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f13997k;

    /* renamed from: l, reason: collision with root package name */
    public final Integer f13998l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f13999m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f14000n;

    /* renamed from: o, reason: collision with root package name */
    public final Integer f14001o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f14002p;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f14003q;

    /* renamed from: r, reason: collision with root package name */
    public final Integer f14004r;

    public a() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 262143);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f13988a, aVar.f13988a) && Intrinsics.a(this.f13989b, aVar.f13989b) && Intrinsics.a(this.f13990c, aVar.f13990c) && Intrinsics.a(this.f13991d, aVar.f13991d) && Intrinsics.a(this.f13992e, aVar.f13992e) && Intrinsics.a(this.f13993f, aVar.f13993f) && Intrinsics.a(this.f13994g, aVar.f13994g) && Intrinsics.a(this.h, aVar.h) && this.f13995i == aVar.f13995i && Intrinsics.a(this.f13996j, aVar.f13996j) && Intrinsics.a(this.f13997k, aVar.f13997k) && Intrinsics.a(this.f13998l, aVar.f13998l) && Intrinsics.a(this.f13999m, aVar.f13999m) && Intrinsics.a(this.f14000n, aVar.f14000n) && Intrinsics.a(this.f14001o, aVar.f14001o) && Intrinsics.a(this.f14002p, aVar.f14002p) && Intrinsics.a(this.f14003q, aVar.f14003q) && Intrinsics.a(this.f14004r, aVar.f14004r)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        Integer num = this.f13988a;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.f13989b;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.f13990c;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num4 = this.f13991d;
        if (num4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Drawable drawable = this.f13992e;
        if (drawable == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = drawable.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Drawable drawable2 = this.f13993f;
        if (drawable2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = drawable2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Drawable drawable3 = this.f13994g;
        if (drawable3 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = drawable3.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Drawable drawable4 = this.h;
        if (drawable4 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = drawable4.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        boolean z10 = this.f13995i;
        int i19 = z10;
        if (z10 != 0) {
            i19 = 1;
        }
        int hashCode16 = (this.f13996j.hashCode() + ((i18 + i19) * 31)) * 31;
        Integer num5 = this.f13997k;
        if (num5 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num5.hashCode();
        }
        int i20 = (hashCode16 + hashCode9) * 31;
        Integer num6 = this.f13998l;
        if (num6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num6.hashCode();
        }
        int i21 = (i20 + hashCode10) * 31;
        Integer num7 = this.f13999m;
        if (num7 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num7.hashCode();
        }
        int i22 = (i21 + hashCode11) * 31;
        Integer num8 = this.f14000n;
        if (num8 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = num8.hashCode();
        }
        int i23 = (i22 + hashCode12) * 31;
        Integer num9 = this.f14001o;
        if (num9 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = num9.hashCode();
        }
        int i24 = (i23 + hashCode13) * 31;
        Integer num10 = this.f14002p;
        if (num10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = num10.hashCode();
        }
        int i25 = (i24 + hashCode14) * 31;
        Integer num11 = this.f14003q;
        if (num11 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = num11.hashCode();
        }
        int i26 = (i25 + hashCode15) * 31;
        Integer num12 = this.f14004r;
        if (num12 != null) {
            i10 = num12.hashCode();
        }
        return i26 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VectorTextViewParams(drawableStartRes=");
        sb2.append(this.f13988a);
        sb2.append(", drawableEndRes=");
        sb2.append(this.f13989b);
        sb2.append(", drawableBottomRes=");
        sb2.append(this.f13990c);
        sb2.append(", drawableTopRes=");
        sb2.append(this.f13991d);
        sb2.append(", drawableStart=");
        sb2.append(this.f13992e);
        sb2.append(", drawableEnd=");
        sb2.append(this.f13993f);
        sb2.append(", drawableBottom=");
        sb2.append(this.f13994g);
        sb2.append(", drawableTop=");
        sb2.append(this.h);
        sb2.append(", isRtlLayout=");
        sb2.append(this.f13995i);
        sb2.append(", contentDescription=");
        sb2.append((Object) this.f13996j);
        sb2.append(", compoundDrawablePadding=");
        sb2.append(this.f13997k);
        sb2.append(", iconWidth=");
        sb2.append(this.f13998l);
        sb2.append(", iconHeight=");
        sb2.append(this.f13999m);
        sb2.append(", compoundDrawablePaddingRes=");
        sb2.append(this.f14000n);
        sb2.append(", tintColor=");
        sb2.append(this.f14001o);
        sb2.append(", widthRes=");
        sb2.append(this.f14002p);
        sb2.append(", heightRes=");
        sb2.append(this.f14003q);
        sb2.append(", squareSizeRes=");
        return a0.a.m(sb2, this.f14004r, ')');
    }

    public a(Integer num, Integer num2, Integer num3, Integer num4, String str, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, int i10) {
        Integer num13 = (i10 & 1) != 0 ? null : num;
        Integer num14 = (i10 & 2) != 0 ? null : num2;
        Integer num15 = (i10 & 4) != 0 ? null : num3;
        Integer num16 = (i10 & 8) != 0 ? null : num4;
        String contentDescription = (i10 & 512) != 0 ? "" : str;
        Integer num17 = (i10 & 1024) != 0 ? null : num5;
        Integer num18 = (i10 & 2048) != 0 ? null : num6;
        Integer num19 = (i10 & 4096) != 0 ? null : num7;
        Integer num20 = (i10 & 8192) != 0 ? null : num8;
        Integer num21 = (i10 & 16384) != 0 ? null : num9;
        Integer num22 = (32768 & i10) != 0 ? null : num10;
        Integer num23 = (65536 & i10) != 0 ? null : num11;
        Integer num24 = (i10 & 131072) != 0 ? null : num12;
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.f13988a = num13;
        this.f13989b = num14;
        this.f13990c = num15;
        this.f13991d = num16;
        this.f13992e = null;
        this.f13993f = null;
        this.f13994g = null;
        this.h = null;
        this.f13995i = false;
        this.f13996j = contentDescription;
        this.f13997k = num17;
        this.f13998l = num18;
        this.f13999m = num19;
        this.f14000n = num20;
        this.f14001o = num21;
        this.f14002p = num22;
        this.f14003q = num23;
        this.f14004r = num24;
    }
}
