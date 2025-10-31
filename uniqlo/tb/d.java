package tb;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.fido.zzam;
import com.google.android.gms.internal.fido.zzan;
import com.google.android.gms.internal.fido.zzch;
import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-fido@@20.1.0 */
/* loaded from: classes.dex */
public final class d extends pe.m {

    @NonNull
    public static final Parcelable.Creator<d> CREATOR = new x0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final byte[] f31590a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final byte[] f31591b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final byte[] f31592c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final byte[] f31593d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f31594e;

    public d(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull byte[] bArr4, byte[] bArr5) {
        com.google.android.gms.common.internal.r.j(bArr);
        this.f31590a = bArr;
        com.google.android.gms.common.internal.r.j(bArr2);
        this.f31591b = bArr2;
        com.google.android.gms.common.internal.r.j(bArr3);
        this.f31592c = bArr3;
        com.google.android.gms.common.internal.r.j(bArr4);
        this.f31593d = bArr4;
        this.f31594e = bArr5;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (!Arrays.equals(this.f31590a, dVar.f31590a) || !Arrays.equals(this.f31591b, dVar.f31591b) || !Arrays.equals(this.f31592c, dVar.f31592c) || !Arrays.equals(this.f31593d, dVar.f31593d) || !Arrays.equals(this.f31594e, dVar.f31594e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f31590a)), Integer.valueOf(Arrays.hashCode(this.f31591b)), Integer.valueOf(Arrays.hashCode(this.f31592c)), Integer.valueOf(Arrays.hashCode(this.f31593d)), Integer.valueOf(Arrays.hashCode(this.f31594e))});
    }

    @NonNull
    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f31590a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f31591b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f31592c;
        zza.zzb("authenticatorData", zzf3.zzg(bArr3, 0, bArr3.length));
        zzch zzf4 = zzch.zzf();
        byte[] bArr4 = this.f31593d;
        zza.zzb("signature", zzf4.zzg(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f31594e;
        if (bArr5 != null) {
            zza.zzb("userHandle", zzch.zzf().zzg(bArr5, 0, bArr5.length));
        }
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.d(parcel, 2, this.f31590a, false);
        gb.b.d(parcel, 3, this.f31591b, false);
        gb.b.d(parcel, 4, this.f31592c, false);
        gb.b.d(parcel, 5, this.f31593d, false);
        gb.b.d(parcel, 6, this.f31594e, false);
        gb.b.s(r10, parcel);
    }
}
