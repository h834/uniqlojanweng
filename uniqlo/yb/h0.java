package yb;

import android.os.Bundle;
import android.text.TextUtils;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class h0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36975a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36976b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36977c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36978d;

    public /* synthetic */ h0(i3 i3Var, Bundle bundle, long j10) {
        this.f36977c = i3Var;
        this.f36978d = bundle;
        this.f36976b = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f36975a;
        long j10 = this.f36976b;
        Object obj = this.f36977c;
        Object obj2 = this.f36978d;
        switch (i10) {
            case 0:
                t tVar = (t) obj2;
                String str = (String) obj;
                tVar.i();
                com.google.android.gms.common.internal.r.f(str);
                w.b bVar = tVar.f37302d;
                Integer num = (Integer) bVar.getOrDefault(str, null);
                if (num != null) {
                    k4 t7 = tVar.m().t(false);
                    int intValue = num.intValue() - 1;
                    if (intValue == 0) {
                        bVar.remove(str);
                        w.b bVar2 = tVar.f37301c;
                        Long l10 = (Long) bVar2.getOrDefault(str, null);
                        if (l10 == null) {
                            tVar.zzj().f37404i.a("First ad unit exposure time was never set");
                        } else {
                            long longValue = j10 - l10.longValue();
                            bVar2.remove(str);
                            tVar.s(str, longValue, t7);
                        }
                        if (bVar.isEmpty()) {
                            long j11 = tVar.f37303e;
                            if (j11 == 0) {
                                tVar.zzj().f37404i.a("First ad exposure time was never set");
                                return;
                            } else {
                                tVar.r(j10 - j11, t7);
                                tVar.f37303e = 0L;
                                return;
                            }
                        }
                        return;
                    }
                    bVar.put(str, Integer.valueOf(intValue));
                    return;
                }
                tVar.zzj().f37404i.b("Call to endAdUnitExposure for unknown ad unit id", str);
                return;
            default:
                i3 i3Var = (i3) obj;
                Bundle bundle = (Bundle) obj2;
                if (TextUtils.isEmpty(i3Var.j().t())) {
                    i3Var.t(bundle, 0, j10);
                    return;
                } else {
                    i3Var.zzj().f37409t.a("Using developer consent only; google app id found");
                    return;
                }
        }
    }

    public h0(t tVar, String str, long j10) {
        this.f36977c = str;
        this.f36976b = j10;
        this.f36978d = tVar;
    }
}
