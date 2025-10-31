package wb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-maps@@18.0.0 */
/* loaded from: classes.dex */
public final class d extends gb.a {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new i();

    /* renamed from: a, reason: collision with root package name */
    public final int f34139a;

    /* renamed from: b, reason: collision with root package name */
    public final int f34140b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f34141c;

    public d(byte[] bArr, int i10, int i11) {
        this.f34139a = i10;
        this.f34140b = i11;
        this.f34141c = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.g(parcel, 2, this.f34139a);
        gb.b.g(parcel, 3, this.f34140b);
        gb.b.d(parcel, 4, this.f34141c, false);
        gb.b.s(r10, parcel);
    }
}
