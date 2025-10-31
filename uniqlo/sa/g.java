package sa;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbv;
import java.util.ArrayList;

/* compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
@VisibleForTesting
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final v f30652a;

    /* renamed from: b, reason: collision with root package name */
    public final n f30653b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f30654c;

    /* renamed from: d, reason: collision with root package name */
    public final zzbv f30655d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f30656e;

    @VisibleForTesting
    public g(zzbv zzbvVar) {
        v zzd = zzbvVar.zzd();
        mb.c zzr = zzbvVar.zzr();
        com.google.android.gms.common.internal.r.j(zzd);
        this.f30652a = zzd;
        this.f30654c = new ArrayList();
        n nVar = new n(this, zzr);
        nVar.f30671f = true;
        this.f30653b = nVar;
        this.f30655d = zzbvVar;
    }
}
