package pe;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class x extends c {

    @NonNull
    public static final Parcelable.Creator<x> CREATOR = new k0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27456a;

    /* renamed from: b, reason: collision with root package name */
    public final String f27457b;

    public x(@NonNull String str, @NonNull String str2) {
        com.google.android.gms.common.internal.r.f(str);
        this.f27456a = str;
        com.google.android.gms.common.internal.r.f(str2);
        this.f27457b = str2;
    }

    @Override // pe.c
    @NonNull
    public final String X() {
        return "twitter.com";
    }

    @Override // pe.c
    @NonNull
    public final c Y() {
        return new x(this.f27456a, this.f27457b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27456a, false);
        gb.b.m(parcel, 2, this.f27457b, false);
        gb.b.s(r10, parcel);
    }
}
