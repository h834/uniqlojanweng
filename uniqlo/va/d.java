package va;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.auth.zza;
import com.google.android.gms.internal.auth.zzc;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes.dex */
public final class d extends zza implements f {
    public d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.IWorkAccountService");
    }

    @Override // va.f
    public final void D(c cVar, Account account) {
        Parcel zza = zza();
        zzc.zze(zza, cVar);
        zzc.zzd(zza, account);
        zzc(3, zza);
    }

    @Override // va.f
    public final void N(boolean z10) {
        Parcel zza = zza();
        zzc.zzc(zza, z10);
        zzc(1, zza);
    }

    @Override // va.f
    public final void W(c cVar, String str) {
        Parcel zza = zza();
        zzc.zze(zza, cVar);
        zza.writeString(str);
        zzc(2, zza);
    }
}
