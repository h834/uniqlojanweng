package pe;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class d extends c {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new p0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27399a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27400b;

    /* renamed from: c, reason: collision with root package name */
    public final String f27401c;

    /* renamed from: d, reason: collision with root package name */
    public String f27402d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f27403e;

    public d(String str, String str2, String str3, String str4, boolean z10) {
        com.google.android.gms.common.internal.r.f(str);
        this.f27399a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f27400b = str2;
        this.f27401c = str3;
        this.f27402d = str4;
        this.f27403e = z10;
    }

    @Override // pe.c
    @NonNull
    public final String X() {
        return "password";
    }

    @Override // pe.c
    @NonNull
    public final c Y() {
        return new d(this.f27399a, this.f27400b, this.f27401c, this.f27402d, this.f27403e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27399a, false);
        gb.b.m(parcel, 2, this.f27400b, false);
        gb.b.m(parcel, 3, this.f27401c, false);
        gb.b.m(parcel, 4, this.f27402d, false);
        gb.b.a(parcel, 5, this.f27403e);
        gb.b.s(r10, parcel);
    }
}
