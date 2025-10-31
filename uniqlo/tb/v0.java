package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class v0 extends gb.a {
    public static final Parcelable.Creator<v0> CREATOR = new w0();

    /* renamed from: a, reason: collision with root package name */
    public final boolean f31646a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f31647b;

    public v0(@NonNull boolean z10, byte[] bArr) {
        this.f31646a = z10;
        this.f31647b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (this.f31646a != v0Var.f31646a || !Arrays.equals(this.f31647b, v0Var.f31647b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f31646a), this.f31647b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.a(parcel, 1, this.f31646a);
        gb.b.d(parcel, 2, this.f31647b, false);
        gb.b.s(r10, parcel);
    }
}
