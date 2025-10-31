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
public final class e extends pe.m {

    @NonNull
    public static final Parcelable.Creator<e> CREATOR = new y0();

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final byte[] f31599a;

    /* renamed from: b, reason: collision with root package name */
    @NonNull
    public final byte[] f31600b;

    /* renamed from: c, reason: collision with root package name */
    @NonNull
    public final byte[] f31601c;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final String[] f31602d;

    public e(@NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, @NonNull String[] strArr) {
        com.google.android.gms.common.internal.r.j(bArr);
        this.f31599a = bArr;
        com.google.android.gms.common.internal.r.j(bArr2);
        this.f31600b = bArr2;
        com.google.android.gms.common.internal.r.j(bArr3);
        this.f31601c = bArr3;
        com.google.android.gms.common.internal.r.j(strArr);
        this.f31602d = strArr;
    }

    public final boolean equals(@NonNull Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!Arrays.equals(this.f31599a, eVar.f31599a) || !Arrays.equals(this.f31600b, eVar.f31600b) || !Arrays.equals(this.f31601c, eVar.f31601c)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f31599a)), Integer.valueOf(Arrays.hashCode(this.f31600b)), Integer.valueOf(Arrays.hashCode(this.f31601c))});
    }

    @NonNull
    public final String toString() {
        zzam zza = zzan.zza(this);
        zzch zzf = zzch.zzf();
        byte[] bArr = this.f31599a;
        zza.zzb("keyHandle", zzf.zzg(bArr, 0, bArr.length));
        zzch zzf2 = zzch.zzf();
        byte[] bArr2 = this.f31600b;
        zza.zzb("clientDataJSON", zzf2.zzg(bArr2, 0, bArr2.length));
        zzch zzf3 = zzch.zzf();
        byte[] bArr3 = this.f31601c;
        zza.zzb("attestationObject", zzf3.zzg(bArr3, 0, bArr3.length));
        zza.zzb("transports", Arrays.toString(this.f31602d));
        return zza.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i10) {
        int r10 = gb.b.r(20293, parcel);
        gb.b.d(parcel, 2, this.f31599a, false);
        gb.b.d(parcel, 3, this.f31600b, false);
        gb.b.d(parcel, 4, this.f31601c, false);
        gb.b.n(parcel, 5, this.f31602d, false);
        gb.b.s(r10, parcel);
    }
}
