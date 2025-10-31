package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class d1 extends gb.a {
    public static final Parcelable.Creator<d1> CREATOR = new e1();

    /* renamed from: a, reason: collision with root package name */
    public final long f31595a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final byte[] f31596b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final byte[] f31597c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final byte[] f31598d;

    public d1(long j10, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3) {
        this.f31595a = j10;
        com.google.android.gms.common.internal.r.j(bArr);
        this.f31596b = bArr;
        com.google.android.gms.common.internal.r.j(bArr2);
        this.f31597c = bArr2;
        com.google.android.gms.common.internal.r.j(bArr3);
        this.f31598d = bArr3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        if (this.f31595a != d1Var.f31595a || !Arrays.equals(this.f31596b, d1Var.f31596b) || !Arrays.equals(this.f31597c, d1Var.f31597c) || !Arrays.equals(this.f31598d, d1Var.f31598d)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f31595a), this.f31596b, this.f31597c, this.f31598d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.j(parcel, 1, this.f31595a);
        gb.b.d(parcel, 2, this.f31596b, false);
        gb.b.d(parcel, 3, this.f31597c, false);
        gb.b.d(parcel, 4, this.f31598d, false);
        gb.b.s(r10, parcel);
    }
}
