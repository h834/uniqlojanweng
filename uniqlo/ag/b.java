package ag;

import je.a;
import lq.c;

/* compiled from: AnalyticsEventsManager.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final je.a f851a;

    /* renamed from: b, reason: collision with root package name */
    public final lq.v f852b;

    /* renamed from: c, reason: collision with root package name */
    public a.InterfaceC0258a f853c;

    /* compiled from: AnalyticsEventsManager.java */
    /* loaded from: classes2.dex */
    public class a implements bq.g<String> {
        public a() {
        }

        @Override // bq.g
        public final void a(c.b bVar) {
            mp.t.z("Subscribing to analytics events.");
            b bVar2 = b.this;
            bVar2.f853c = bVar2.f851a.e("fiam", new n(bVar));
        }
    }

    public b(je.a aVar) {
        this.f851a = aVar;
        a aVar2 = new a();
        bq.a aVar3 = bq.a.BUFFER;
        int i10 = bq.e.f6943a;
        if (aVar3 != null) {
            lq.v c10 = new lq.c(aVar2, aVar3).c();
            this.f852b = c10;
            c10.f(new tq.c());
            return;
        }
        throw new NullPointerException("mode is null");
    }
}
