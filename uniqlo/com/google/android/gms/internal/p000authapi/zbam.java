package com.google.android.gms.internal.p000authapi;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.g;
import za.b;
import za.e;
import za.f;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class zbam extends zba {
    public zbam(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.identity.internal.ISignInService");
    }

    public final void zbc(zbac zbacVar, b bVar) {
        Parcel zba = zba();
        zbc.zbd(zba, zbacVar);
        zbc.zbc(zba, bVar);
        zbb(1, zba);
    }

    public final void zbd(zbaf zbafVar, e eVar, String str) {
        Parcel zba = zba();
        zbc.zbd(zba, zbafVar);
        zbc.zbc(zba, eVar);
        zba.writeString(str);
        zbb(4, zba);
    }

    public final void zbe(zbah zbahVar, f fVar) {
        Parcel zba = zba();
        zbc.zbd(zba, zbahVar);
        zbc.zbc(zba, fVar);
        zbb(3, zba);
    }

    public final void zbf(g gVar, String str) {
        Parcel zba = zba();
        zbc.zbd(zba, gVar);
        zba.writeString(str);
        zbb(2, zba);
    }
}
