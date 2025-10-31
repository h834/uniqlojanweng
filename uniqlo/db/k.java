package db;

import android.os.Parcel;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.internal.p000authapi.zbc;

/* compiled from: com.google.android.gms:play-services-auth@@20.7.0 */
/* loaded from: classes.dex */
public final class k extends l {
    public k(com.google.android.gms.common.api.d dVar) {
        super(dVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.c
    public final void doExecute(a.b bVar) {
        g gVar = (g) bVar;
        r rVar = (r) gVar.getService();
        j jVar = new j(this);
        Parcel zba = rVar.zba();
        zbc.zbd(zba, jVar);
        zbc.zbc(zba, gVar.f11921a);
        rVar.zbb(103, zba);
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final /* bridge */ /* synthetic */ com.google.android.gms.common.api.g createFailedResult(Status status) {
        return status;
    }
}
