package vb;

import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.internal.location.zzaa;
import com.google.android.gms.internal.location.zzah;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class w extends zzah {

    /* renamed from: a, reason: collision with root package name */
    public final TaskCompletionSource f33323a;

    /* renamed from: b, reason: collision with root package name */
    public final f5.c f33324b;

    public w(TaskCompletionSource taskCompletionSource, f5.c cVar) {
        this.f33323a = taskCompletionSource;
        this.f33324b = cVar;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzb(zzaa zzaaVar) {
        com.google.android.gms.common.api.internal.t.a(zzaaVar.getStatus(), null, this.f33323a);
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() {
        f5.c cVar = this.f33324b;
        e eVar = (e) cVar.f13590a;
        x xVar = (x) cVar.f13591b;
        com.google.android.gms.common.api.internal.j jVar = (com.google.android.gms.common.api.internal.j) cVar.f13592c;
        xVar.f33325a = false;
        j.a<?> aVar = jVar.f8575c;
        if (aVar != null) {
            eVar.doUnregisterEventListener(aVar);
        }
    }
}
