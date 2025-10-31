package vb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class o extends gb.a {

    @NonNull
    public static final Parcelable.Creator<o> CREATOR = new r0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f33301a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33302b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f33303c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f33304d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f33305e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f33306f;

    public o(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f33301a = z10;
        this.f33302b = z11;
        this.f33303c = z12;
        this.f33304d = z13;
        this.f33305e = z14;
        this.f33306f = z15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f33301a);
        gb.b.a(parcel, 2, this.f33302b);
        gb.b.a(parcel, 3, this.f33303c);
        gb.b.a(parcel, 4, this.f33304d);
        gb.b.a(parcel, 5, this.f33305e);
        gb.b.a(parcel, 6, this.f33306f);
        gb.b.s(r10, parcel);
    }
}
