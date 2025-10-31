package q5;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import java.util.UUID;
import r5.a;

/* compiled from: WorkForegroundRunnable.java */
/* loaded from: classes.dex */
public final class w implements Runnable {

    /* renamed from: i, reason: collision with root package name */
    public static final String f28142i = g5.l.f("WorkForegroundRunnable");

    /* renamed from: a, reason: collision with root package name */
    public final r5.c<Void> f28143a = new r5.c<>();

    /* renamed from: b, reason: collision with root package name */
    public final Context f28144b;

    /* renamed from: c, reason: collision with root package name */
    public final p5.s f28145c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.work.d f28146d;

    /* renamed from: e, reason: collision with root package name */
    public final g5.g f28147e;

    /* renamed from: f, reason: collision with root package name */
    public final s5.b f28148f;

    /* compiled from: WorkForegroundRunnable.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ r5.c f28149a;

        public a(r5.c cVar) {
            this.f28149a = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            if (w.this.f28143a.f29015a instanceof a.b) {
                return;
            }
            try {
                g5.f fVar = (g5.f) this.f28149a.get();
                if (fVar != null) {
                    g5.l.d().a(w.f28142i, "Updating notification for " + w.this.f28145c.f27071c);
                    w wVar = w.this;
                    r5.c<Void> cVar = wVar.f28143a;
                    g5.g gVar = wVar.f28147e;
                    Context context = wVar.f28144b;
                    UUID uuid = wVar.f28146d.f5994b.f5969a;
                    y yVar = (y) gVar;
                    yVar.getClass();
                    r5.c cVar2 = new r5.c();
                    yVar.f28156a.d(new x(yVar, cVar2, uuid, fVar, context));
                    cVar.k(cVar2);
                    return;
                }
                throw new IllegalStateException("Worker was marked important (" + w.this.f28145c.f27071c + ") but did not provide ForegroundInfo");
            } catch (Throwable th2) {
                w.this.f28143a.j(th2);
            }
        }
    }

    public w(@NonNull Context context, @NonNull p5.s sVar, @NonNull androidx.work.d dVar, @NonNull g5.g gVar, @NonNull s5.b bVar) {
        this.f28144b = context;
        this.f28145c = sVar;
        this.f28146d = dVar;
        this.f28147e = gVar;
        this.f28148f = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f28145c.f27084q && Build.VERSION.SDK_INT < 31) {
            r5.c cVar = new r5.c();
            s5.b bVar = this.f28148f;
            bVar.b().execute(new s1.a(10, this, cVar));
            cVar.d(new a(cVar), bVar.b());
            return;
        }
        this.f28143a.i(null);
    }
}
