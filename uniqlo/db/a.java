package db;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new c();

    /* renamed from: a, reason: collision with root package name */
    public final int f11909a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11910b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f11911c;

    public a(int i10, int i11, Bundle bundle) {
        this.f11909a = i10;
        this.f11910b = i11;
        this.f11911c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f11909a);
        gb.b.g(parcel, 2, this.f11910b);
        gb.b.c(parcel, 3, this.f11911c, false);
        gb.b.s(r10, parcel);
    }
}
