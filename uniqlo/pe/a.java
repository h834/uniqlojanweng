package pe;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new a0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27380a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27381b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27382c;

    /* renamed from: d, reason: collision with root package name */
    public final String f27383d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f27384e;

    /* renamed from: f, reason: collision with root package name */
    public final String f27385f;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f27386i;

    /* renamed from: p, reason: collision with root package name */
    public final String f27387p;

    /* renamed from: q, reason: collision with root package name */
    public int f27388q;

    /* renamed from: r, reason: collision with root package name */
    public final String f27389r;

    /* renamed from: s, reason: collision with root package name */
    public final String f27390s;

    public a(String str, String str2, String str3, String str4, boolean z10, String str5, boolean z11, String str6, int i10, String str7, String str8) {
        this.f27380a = str;
        this.f27381b = str2;
        this.f27382c = str3;
        this.f27383d = str4;
        this.f27384e = z10;
        this.f27385f = str5;
        this.f27386i = z11;
        this.f27387p = str6;
        this.f27388q = i10;
        this.f27389r = str7;
        this.f27390s = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27380a, false);
        gb.b.m(parcel, 2, this.f27381b, false);
        gb.b.m(parcel, 3, this.f27382c, false);
        gb.b.m(parcel, 4, this.f27383d, false);
        gb.b.a(parcel, 5, this.f27384e);
        gb.b.m(parcel, 6, this.f27385f, false);
        gb.b.a(parcel, 7, this.f27386i);
        gb.b.m(parcel, 8, this.f27387p, false);
        gb.b.g(parcel, 9, this.f27388q);
        gb.b.m(parcel, 10, this.f27389r, false);
        gb.b.m(parcel, 11, this.f27390s, false);
        gb.b.s(r10, parcel);
    }
}
