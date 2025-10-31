package xe;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class t implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f35632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f35633b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f35634c;

    public /* synthetic */ t(w wVar, long j10, String str) {
        this.f35632a = wVar;
        this.f35633b = j10;
        this.f35634c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final w wVar = this.f35632a;
        ye.b bVar = wVar.f35652o.f37514b;
        final long j10 = this.f35633b;
        final String str = this.f35634c;
        bVar.a(new Runnable() { // from class: xe.u
            @Override // java.lang.Runnable
            public final void run() {
                boolean z10;
                q qVar = w.this.f35645g;
                z zVar = qVar.f35621n;
                if (zVar != null && zVar.f35664e.get()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    qVar.f35616i.f38331b.c(j10, str);
                }
            }
        });
    }
}
