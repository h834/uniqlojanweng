package yb;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzdw;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class g3 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f36951a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36952b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36953c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36954d;

    /* renamed from: e, reason: collision with root package name */
    public final Boolean f36955e;

    /* renamed from: f, reason: collision with root package name */
    public final long f36956f;

    /* renamed from: g, reason: collision with root package name */
    public final zzdw f36957g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f36958i;

    /* renamed from: j, reason: collision with root package name */
    public final String f36959j;

    public g3(Context context, zzdw zzdwVar, Long l10) {
        this.h = true;
        com.google.android.gms.common.internal.r.j(context);
        Context applicationContext = context.getApplicationContext();
        com.google.android.gms.common.internal.r.j(applicationContext);
        this.f36951a = applicationContext;
        this.f36958i = l10;
        if (zzdwVar != null) {
            this.f36957g = zzdwVar;
            this.f36952b = zzdwVar.zzf;
            this.f36953c = zzdwVar.zze;
            this.f36954d = zzdwVar.zzd;
            this.h = zzdwVar.zzc;
            this.f36956f = zzdwVar.zzb;
            this.f36959j = zzdwVar.zzh;
            Bundle bundle = zzdwVar.zzg;
            if (bundle != null) {
                this.f36955e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
