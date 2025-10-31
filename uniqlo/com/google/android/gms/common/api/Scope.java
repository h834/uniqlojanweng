package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.r;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public final class Scope extends gb.a implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new m();

    /* renamed from: a, reason: collision with root package name */
    public final int f8483a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8484b;

    public Scope() {
        throw null;
    }

    public Scope(int i10, String str) {
        r.g("scopeUri must not be null or empty", str);
        this.f8483a = i10;
        this.f8484b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f8484b.equals(((Scope) obj).f8484b);
    }

    public final int hashCode() {
        return this.f8484b.hashCode();
    }

    @NonNull
    public final String toString() {
        return this.f8484b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f8483a);
        gb.b.m(parcel, 2, this.f8484b, false);
        gb.b.s(r10, parcel);
    }
}
