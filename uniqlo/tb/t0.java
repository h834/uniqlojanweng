package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class t0 extends gb.a {
    public static final Parcelable.Creator<t0> CREATOR = new u0();

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f31643a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f31644b;

    public t0(byte[] bArr, byte[] bArr2) {
        this.f31643a = bArr;
        this.f31644b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        if (!Arrays.equals(this.f31643a, t0Var.f31643a) || !Arrays.equals(this.f31644b, t0Var.f31644b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f31643a, this.f31644b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.d(parcel, 1, this.f31643a, false);
        gb.b.d(parcel, 2, this.f31644b, false);
        gb.b.s(r10, parcel);
    }
}
