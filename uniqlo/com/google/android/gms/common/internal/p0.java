package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class p0 extends zzb {
    public p0() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                c1 c1Var = (c1) zzc.zza(parcel, c1.CREATOR);
                zzc.zzb(parcel);
                y0 y0Var = (y0) this;
                c cVar = y0Var.f8807a;
                r.k(cVar, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
                r.j(c1Var);
                c.zzj(cVar, c1Var);
                r.k(y0Var.f8807a, "onPostInitComplete can be called only once per call to getRemoteService");
                y0Var.f8807a.onPostInitHandler(readInt, readStrongBinder, c1Var.f8683a, y0Var.f8808b);
                y0Var.f8807a = null;
            } else {
                parcel.readInt();
                zzc.zzb(parcel);
                Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
            }
        } else {
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            Bundle bundle = (Bundle) zzc.zza(parcel, Bundle.CREATOR);
            zzc.zzb(parcel);
            y0 y0Var2 = (y0) this;
            r.k(y0Var2.f8807a, "onPostInitComplete can be called only once per call to getRemoteService");
            y0Var2.f8807a.onPostInitHandler(readInt2, readStrongBinder2, bundle, y0Var2.f8808b);
            y0Var2.f8807a = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
