package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class d extends gb.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new x();

    /* renamed from: a, reason: collision with root package name */
    public final int f8687a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8688b;

    public d(int i10, String str) {
        this.f8687a = i10;
        this.f8688b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (dVar.f8687a == this.f8687a && p.a(dVar.f8688b, this.f8688b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8687a;
    }

    @NonNull
    public final String toString() {
        return this.f8687a + ":" + this.f8688b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8687a);
        gb.b.m(parcel, 2, this.f8688b, false);
        gb.b.s(r10, parcel);
    }
}
