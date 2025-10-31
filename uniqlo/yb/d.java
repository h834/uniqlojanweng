package yb;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class d extends gb.a {
    public static final Parcelable.Creator<d> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public String f36869a;

    /* renamed from: b, reason: collision with root package name */
    public String f36870b;

    /* renamed from: c, reason: collision with root package name */
    public z5 f36871c;

    /* renamed from: d, reason: collision with root package name */
    public long f36872d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f36873e;

    /* renamed from: f, reason: collision with root package name */
    public String f36874f;

    /* renamed from: i, reason: collision with root package name */
    public final z f36875i;

    /* renamed from: p, reason: collision with root package name */
    public long f36876p;

    /* renamed from: q, reason: collision with root package name */
    public z f36877q;

    /* renamed from: r, reason: collision with root package name */
    public final long f36878r;

    /* renamed from: s, reason: collision with root package name */
    public final z f36879s;

    public d(d dVar) {
        com.google.android.gms.common.internal.r.j(dVar);
        this.f36869a = dVar.f36869a;
        this.f36870b = dVar.f36870b;
        this.f36871c = dVar.f36871c;
        this.f36872d = dVar.f36872d;
        this.f36873e = dVar.f36873e;
        this.f36874f = dVar.f36874f;
        this.f36875i = dVar.f36875i;
        this.f36876p = dVar.f36876p;
        this.f36877q = dVar.f36877q;
        this.f36878r = dVar.f36878r;
        this.f36879s = dVar.f36879s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 2, this.f36869a, false);
        gb.b.m(parcel, 3, this.f36870b, false);
        gb.b.l(parcel, 4, this.f36871c, i10, false);
        gb.b.j(parcel, 5, this.f36872d);
        gb.b.a(parcel, 6, this.f36873e);
        gb.b.m(parcel, 7, this.f36874f, false);
        gb.b.l(parcel, 8, this.f36875i, i10, false);
        gb.b.j(parcel, 9, this.f36876p);
        gb.b.l(parcel, 10, this.f36877q, i10, false);
        gb.b.j(parcel, 11, this.f36878r);
        gb.b.l(parcel, 12, this.f36879s, i10, false);
        gb.b.s(r10, parcel);
    }

    public d(String str, String str2, z5 z5Var, long j10, boolean z10, String str3, z zVar, long j11, z zVar2, long j12, z zVar3) {
        this.f36869a = str;
        this.f36870b = str2;
        this.f36871c = z5Var;
        this.f36872d = j10;
        this.f36873e = z10;
        this.f36874f = str3;
        this.f36875i = zVar;
        this.f36876p = j11;
        this.f36877q = zVar2;
        this.f36878r = j12;
        this.f36879s = zVar3;
    }
}
