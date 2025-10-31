package yb;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.2 */
/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36749a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f36750b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36751c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f36752d;

    public /* synthetic */ a(i0 i0Var, Object obj, long j10, int i10) {
        this.f36749a = i10;
        this.f36751c = obj;
        this.f36750b = j10;
        this.f36752d = i0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f36749a;
        Object obj = null;
        long j10 = this.f36750b;
        Object obj2 = this.f36751c;
        i0 i0Var = this.f36752d;
        switch (i10) {
            case 0:
                t tVar = (t) i0Var;
                String str = (String) obj2;
                tVar.i();
                com.google.android.gms.common.internal.r.f(str);
                w.b bVar = tVar.f37302d;
                if (bVar.isEmpty()) {
                    tVar.f37303e = j10;
                }
                Integer num = (Integer) bVar.getOrDefault(str, null);
                if (num != null) {
                    bVar.put(str, Integer.valueOf(num.intValue() + 1));
                    return;
                } else if (bVar.f33700c >= 100) {
                    tVar.zzj().f37407r.a("Too many ads visible");
                    return;
                } else {
                    bVar.put(str, 1);
                    tVar.f37301c.put(str, Long.valueOf(j10));
                    return;
                }
            default:
                j4 j4Var = (j4) i0Var;
                j4Var.x((k4) obj2, false, j10);
                j4Var.f37051f = null;
                m4 n10 = j4Var.n();
                n10.i();
                n10.p();
                n10.s(new com.google.android.gms.common.api.internal.p0(3, n10, obj));
                return;
        }
    }
}
