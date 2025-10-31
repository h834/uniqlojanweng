package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class b0 extends gb.a {
    public static final Parcelable.Creator<b0> CREATOR = new c0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final byte[][] f31588a;

    public b0(@NonNull byte[][] bArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        if (bArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        com.google.android.gms.common.internal.r.b(z10);
        if (1 != ((bArr.length & 1) ^ 1)) {
            z11 = false;
        } else {
            z11 = true;
        }
        com.google.android.gms.common.internal.r.b(z11);
        for (int i10 = 0; i10 < bArr.length; i10 += 2) {
            if (i10 != 0 && bArr[i10] == null) {
                z12 = false;
            } else {
                z12 = true;
            }
            com.google.android.gms.common.internal.r.b(z12);
            int i11 = i10 + 1;
            if (bArr[i11] != null) {
                z13 = true;
            } else {
                z13 = false;
            }
            com.google.android.gms.common.internal.r.b(z13);
            int length = bArr[i11].length;
            if (length != 32 && length != 64) {
                z14 = false;
            } else {
                z14 = true;
            }
            com.google.android.gms.common.internal.r.b(z14);
        }
        this.f31588a = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        return Arrays.deepEquals(this.f31588a, ((b0) obj).f31588a);
    }

    public final int hashCode() {
        int i10 = 0;
        for (byte[] bArr : this.f31588a) {
            i10 ^= Arrays.hashCode(new Object[]{bArr});
        }
        return i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        byte[][] bArr = this.f31588a;
        if (bArr != null) {
            int r11 = gb.b.r(1, parcel);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            gb.b.s(r11, parcel);
        }
        gb.b.s(r10, parcel);
    }
}
