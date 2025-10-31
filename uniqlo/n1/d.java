package n1;

import android.util.Pair;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.emoji2.text.d;
import androidx.emoji2.text.g;
import androidx.media3.exoplayer.source.i;
import com.google.firebase.perf.session.gauges.GaugeManager;
import h2.a1;
import h5.r;
import h5.r0;
import java.util.Iterator;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;
import n4.l;
import n4.m;
import p5.v;
import se.h;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23820a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23821b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23822c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23823d;

    public /* synthetic */ d(int i10, Object obj, Object obj2, Object obj3) {
        this.f23820a = i10;
        this.f23821b = obj;
        this.f23822c = obj2;
        this.f23823d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f23820a) {
            case 0:
                EmojiCompatInitializer.b bVar = (EmojiCompatInitializer.b) this.f23821b;
                d.h hVar = (d.h) this.f23822c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f23823d;
                bVar.getClass();
                try {
                    androidx.emoji2.text.g a10 = androidx.emoji2.text.a.a(bVar.f3246a);
                    if (a10 != null) {
                        g.b bVar2 = (g.b) a10.f3262a;
                        synchronized (bVar2.f3282d) {
                            bVar2.f3284f = threadPoolExecutor;
                        }
                        a10.f3262a.a(new androidx.emoji2.text.e(hVar, threadPoolExecutor));
                        return;
                    }
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                } catch (Throwable th2) {
                    hVar.a(th2);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                a1.a aVar = (a1.a) this.f23821b;
                Pair pair = (Pair) this.f23822c;
                a1.this.h.V(((Integer) pair.first).intValue(), (i.b) pair.second, (t2.k) this.f23823d);
                return;
            case 2:
                l this$0 = (l) this.f23821b;
                r4.e query = (r4.e) this.f23822c;
                m queryInterceptorProgram = (m) this.f23823d;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(query, "$query");
                Intrinsics.checkNotNullParameter(queryInterceptorProgram, "$queryInterceptorProgram");
                this$0.getClass();
                query.h();
                queryInterceptorProgram.getClass();
                throw null;
            case 3:
                r rVar = (r) this.f23821b;
                ce.e eVar = (ce.e) this.f23822c;
                r0 r0Var = (r0) this.f23823d;
                String str = r.f15517l;
                rVar.getClass();
                try {
                    z10 = ((Boolean) eVar.get()).booleanValue();
                } catch (InterruptedException | ExecutionException unused) {
                    z10 = true;
                }
                synchronized (rVar.f15527k) {
                    p5.l a11 = v.a(r0Var.f15531c);
                    String str2 = a11.f27060a;
                    if (rVar.c(str2) == r0Var) {
                        rVar.b(str2);
                    }
                    g5.l.d().a(r.f15517l, r.class.getSimpleName() + " " + str2 + " executed; reschedule = " + z10);
                    Iterator it = rVar.f15526j.iterator();
                    while (it.hasNext()) {
                        ((h5.d) it.next()).e(a11, z10);
                    }
                }
                return;
            case 4:
                se.g gVar = (se.g) this.f23821b;
                Runnable runnable = (Runnable) this.f23822c;
                h.b bVar3 = (h.b) this.f23823d;
                gVar.getClass();
                gVar.f30743a.execute(new l0.g(10, runnable, bVar3));
                return;
            default:
                ((GaugeManager) this.f23821b).lambda$startCollectingGauges$2((String) this.f23822c, (yg.d) this.f23823d);
                return;
        }
    }
}
