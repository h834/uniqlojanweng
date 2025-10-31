package yb;

import com.google.android.gms.internal.measurement.zzb;
import com.google.android.gms.internal.measurement.zzfr;

/* compiled from: com.google.android.gms:play-services-measurement@@22.1.2 */
/* loaded from: classes.dex */
public final class u1 extends w.f<String, zzb> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f37325a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(r1 r1Var) {
        super(20);
        this.f37325a = r1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // w.f
    public final zzb create(String str) {
        String str2 = str;
        com.google.android.gms.common.internal.r.f(str2);
        r1 r1Var = this.f37325a;
        r1Var.m();
        com.google.android.gms.common.internal.r.f(str2);
        if (!r1Var.E(str2)) {
            return null;
        }
        w.b bVar = r1Var.f37246q;
        if (bVar.containsKey(str2) && bVar.getOrDefault(str2, null) != 0) {
            r1Var.v(str2, (zzfr.zzd) bVar.getOrDefault(str2, null));
        } else {
            r1Var.I(str2);
        }
        return r1Var.f37248s.snapshot().get(str2);
    }
}
