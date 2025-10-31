package com.google.android.gms.common.internal;

import android.os.Parcel;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;

/* compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* loaded from: classes.dex */
public abstract class p1 extends zzb implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8782a = 0;

    public p1() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(((fb.s) this).f13707b);
        } else {
            pb.a zzd = ((fb.s) this).zzd();
            parcel2.writeNoException();
            zzc.zze(parcel2, zzd);
        }
        return true;
    }
}
