package q5;

import android.content.Context;
import java.util.UUID;
import r5.a;

/* compiled from: WorkForegroundUpdater.java */
/* loaded from: classes.dex */
public final class x implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r5.c f28151a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UUID f28152b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g5.f f28153c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f28154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f28155e;

    public x(y yVar, r5.c cVar, UUID uuid, g5.f fVar, Context context) {
        this.f28155e = yVar;
        this.f28151a = cVar;
        this.f28152b = uuid;
        this.f28153c = fVar;
        this.f28154d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.f28151a.f29015a instanceof a.b)) {
                String uuid = this.f28152b.toString();
                p5.s t7 = this.f28155e.f28158c.t(uuid);
                if (t7 != null && !t7.f27070b.isFinished()) {
                    ((h5.r) this.f28155e.f28157b).e(uuid, this.f28153c);
                    this.f28154d.startService(androidx.work.impl.foreground.a.a(this.f28154d, p5.v.a(t7), this.f28153c));
                } else {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
            }
            this.f28151a.i(null);
        } catch (Throwable th2) {
            this.f28151a.j(th2);
        }
    }
}
