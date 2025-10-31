package vb;

import com.google.android.gms.common.api.internal.j;
import com.google.android.gms.internal.location.zzbe;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: com.google.android.gms:play-services-location@@20.0.0 */
/* loaded from: classes.dex */
public final class u extends x {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.common.api.internal.j f33318b;

    public u(e eVar, com.google.android.gms.common.api.internal.j jVar) {
        this.f33318b = jVar;
    }

    @Override // com.google.android.gms.common.api.internal.p
    public final void accept(Object obj, Object obj2) {
        zzbe zzbeVar = (zzbe) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        if (this.f33325a) {
            v vVar = new v(taskCompletionSource);
            j.a aVar = this.f33318b.f8575c;
            if (aVar != null) {
                zzbeVar.zzy(aVar, vVar);
            }
        }
    }
}
