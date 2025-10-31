package yb;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class u5 extends gb.a {
    public static final Parcelable.Creator<u5> CREATOR = new f6();
    public final long A;
    public final List<String> B;
    public final String C;
    public final String D;
    public final String E;
    public final String F;
    public final boolean G;
    public final long H;
    public final int I;
    public final String J;
    public final int K;
    public final long L;
    public final String M;
    public final String N;

    /* renamed from: a, reason: collision with root package name */
    public final String f37339a;

    /* renamed from: b, reason: collision with root package name */
    public final String f37340b;

    /* renamed from: c, reason: collision with root package name */
    public final String f37341c;

    /* renamed from: d, reason: collision with root package name */
    public final String f37342d;

    /* renamed from: e, reason: collision with root package name */
    public final long f37343e;

    /* renamed from: f, reason: collision with root package name */
    public final long f37344f;

    /* renamed from: i, reason: collision with root package name */
    public final String f37345i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f37346p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f37347q;

    /* renamed from: r, reason: collision with root package name */
    public final long f37348r;

    /* renamed from: s, reason: collision with root package name */
    public final String f37349s;

    /* renamed from: t, reason: collision with root package name */
    @Deprecated
    public final long f37350t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final int f37351v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f37352w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f37353x;

    /* renamed from: y, reason: collision with root package name */
    public final String f37354y;

    /* renamed from: z, reason: collision with root package name */
    public final Boolean f37355z;

    public u5(String str, String str2, String str3, long j10, String str4, long j11, long j12, String str5, boolean z10, boolean z11, String str6, long j13, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j14, List list, String str8, String str9, String str10, boolean z14, long j15, int i11, String str11, int i12, long j16, String str12, String str13) {
        com.google.android.gms.common.internal.r.f(str);
        this.f37339a = str;
        this.f37340b = TextUtils.isEmpty(str2) ? null : str2;
        this.f37341c = str3;
        this.f37348r = j10;
        this.f37342d = str4;
        this.f37343e = j11;
        this.f37344f = j12;
        this.f37345i = str5;
        this.f37346p = z10;
        this.f37347q = z11;
        this.f37349s = str6;
        this.f37350t = 0L;
        this.u = j13;
        this.f37351v = i10;
        this.f37352w = z12;
        this.f37353x = z13;
        this.f37354y = str7;
        this.f37355z = bool;
        this.A = j14;
        this.B = list;
        this.C = null;
        this.D = str8;
        this.E = str9;
        this.F = str10;
        this.G = z14;
        this.H = j15;
        this.I = i11;
        this.J = str11;
        this.K = i12;
        this.L = j16;
        this.M = str12;
        this.N = str13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f37339a, false);
        gb.b.m(parcel, 3, this.f37340b, false);
        gb.b.m(parcel, 4, this.f37341c, false);
        gb.b.m(parcel, 5, this.f37342d, false);
        gb.b.j(parcel, 6, this.f37343e);
        gb.b.j(parcel, 7, this.f37344f);
        gb.b.m(parcel, 8, this.f37345i, false);
        gb.b.a(parcel, 9, this.f37346p);
        gb.b.a(parcel, 10, this.f37347q);
        gb.b.j(parcel, 11, this.f37348r);
        gb.b.m(parcel, 12, this.f37349s, false);
        gb.b.j(parcel, 13, this.f37350t);
        gb.b.j(parcel, 14, this.u);
        gb.b.g(parcel, 15, this.f37351v);
        gb.b.a(parcel, 16, this.f37352w);
        gb.b.a(parcel, 18, this.f37353x);
        gb.b.m(parcel, 19, this.f37354y, false);
        gb.b.b(parcel, 21, this.f37355z);
        gb.b.j(parcel, 22, this.A);
        gb.b.o(parcel, 23, this.B);
        gb.b.m(parcel, 24, this.C, false);
        gb.b.m(parcel, 25, this.D, false);
        gb.b.m(parcel, 26, this.E, false);
        gb.b.m(parcel, 27, this.F, false);
        gb.b.a(parcel, 28, this.G);
        gb.b.j(parcel, 29, this.H);
        gb.b.g(parcel, 30, this.I);
        gb.b.m(parcel, 31, this.J, false);
        gb.b.g(parcel, 32, this.K);
        gb.b.j(parcel, 34, this.L);
        gb.b.m(parcel, 35, this.M, false);
        gb.b.m(parcel, 36, this.N, false);
        gb.b.s(r10, parcel);
    }

    public u5(String str, String str2, String str3, String str4, long j10, long j11, String str5, boolean z10, boolean z11, long j12, String str6, long j13, long j14, int i10, boolean z12, boolean z13, String str7, Boolean bool, long j15, ArrayList arrayList, String str8, String str9, String str10, String str11, boolean z14, long j16, int i11, String str12, int i12, long j17, String str13, String str14) {
        this.f37339a = str;
        this.f37340b = str2;
        this.f37341c = str3;
        this.f37348r = j12;
        this.f37342d = str4;
        this.f37343e = j10;
        this.f37344f = j11;
        this.f37345i = str5;
        this.f37346p = z10;
        this.f37347q = z11;
        this.f37349s = str6;
        this.f37350t = j13;
        this.u = j14;
        this.f37351v = i10;
        this.f37352w = z12;
        this.f37353x = z13;
        this.f37354y = str7;
        this.f37355z = bool;
        this.A = j15;
        this.B = arrayList;
        this.C = str8;
        this.D = str9;
        this.E = str10;
        this.F = str11;
        this.G = z14;
        this.H = j16;
        this.I = i11;
        this.J = str12;
        this.K = i12;
        this.L = j17;
        this.M = str13;
        this.N = str14;
    }
}
