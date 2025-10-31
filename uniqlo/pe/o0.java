package pe;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.p002firebaseauthapi.zzag;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class o0 extends n {
    public static final Parcelable.Creator<o0> CREATOR = new n0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27417a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27418b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27419c;

    /* renamed from: d, reason: collision with root package name */
    public final zzahr f27420d;

    /* renamed from: e, reason: collision with root package name */
    public final String f27421e;

    /* renamed from: f, reason: collision with root package name */
    public final String f27422f;

    /* renamed from: i, reason: collision with root package name */
    public final String f27423i;

    public o0(String str, String str2, String str3, zzahr zzahrVar, String str4, String str5, String str6) {
        this.f27417a = zzag.zzb(str);
        this.f27418b = str2;
        this.f27419c = str3;
        this.f27420d = zzahrVar;
        this.f27421e = str4;
        this.f27422f = str5;
        this.f27423i = str6;
    }

    public static o0 Z(zzahr zzahrVar) {
        if (zzahrVar != null) {
            return new o0(null, null, null, zzahrVar, null, null, null);
        }
        throw new NullPointerException("Must specify a non-null webSignInCredential");
    }

    @Override // pe.c
    public final String X() {
        return this.f27417a;
    }

    @Override // pe.c
    public final c Y() {
        return new o0(this.f27417a, this.f27418b, this.f27419c, this.f27420d, this.f27421e, this.f27422f, this.f27423i);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27417a, false);
        gb.b.m(parcel, 2, this.f27418b, false);
        gb.b.m(parcel, 3, this.f27419c, false);
        gb.b.l(parcel, 4, this.f27420d, i10, false);
        gb.b.m(parcel, 5, this.f27421e, false);
        gb.b.m(parcel, 6, this.f27422f, false);
        gb.b.m(parcel, 7, this.f27423i, false);
        gb.b.s(r10, parcel);
    }
}
