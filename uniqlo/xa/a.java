package xa;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class a extends gb.a {

    @NonNull
    public static final Parcelable.Creator<a> CREATOR = new k();

    /* renamed from: a, reason: collision with root package name */
    public final int f35213a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f35214b;

    /* renamed from: c, reason: collision with root package name */
    public final long f35215c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f35216d;

    public a(int i10, long j10, boolean z10, boolean z11) {
        this.f35213a = i10;
        this.f35214b = z10;
        this.f35215c = j10;
        this.f35216d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 1, this.f35213a);
        gb.b.a(parcel, 2, this.f35214b);
        gb.b.j(parcel, 3, this.f35215c);
        gb.b.a(parcel, 4, this.f35216d);
        gb.b.s(r10, parcel);
    }
}
