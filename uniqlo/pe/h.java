package pe;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class h extends c {

    @NonNull
    public static final Parcelable.Creator<h> CREATOR = new c0();

    /* renamed from: a, reason: collision with root package name */
    public final String f27409a;

    public h(String str) {
        com.google.android.gms.common.internal.r.f(str);
        this.f27409a = str;
    }

    @Override // pe.c
    @NonNull
    public final String X() {
        return "github.com";
    }

    @Override // pe.c
    @NonNull
    public final c Y() {
        return new h(this.f27409a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.m(parcel, 1, this.f27409a, false);
        gb.b.s(r10, parcel);
    }
}
