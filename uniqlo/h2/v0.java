package h2;

import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class v0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15434a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15435b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15436c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15438e;

    public /* synthetic */ v0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f15434a = i10;
        this.f15435b = obj;
        this.f15436c = obj2;
        this.f15437d = obj3;
        this.f15438e = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15434a;
        Object obj = this.f15438e;
        Object obj2 = this.f15437d;
        Object obj3 = this.f15436c;
        Object obj4 = this.f15435b;
        switch (i10) {
            case 0:
                Pair pair = (Pair) obj3;
                a1.this.h.m0(((Integer) pair.first).intValue(), (i.b) pair.second, (t2.j) obj2, (t2.k) obj);
                return;
            case 1:
                List list = (List) obj4;
                p5.l lVar = (p5.l) obj3;
                androidx.work.a aVar = (androidx.work.a) obj2;
                WorkDatabase workDatabase = (WorkDatabase) obj;
                String str = h5.v.f15557a;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((h5.t) it.next()).c(lVar.f27060a);
                }
                h5.v.b(aVar, workDatabase, list);
                return;
            case 2:
                ja.a aVar2 = (ja.a) obj4;
                ea.s sVar = (ea.s) obj3;
                ba.j jVar = (ba.j) obj2;
                ea.n nVar = (ea.n) obj;
                Logger logger = ja.a.f17872f;
                aVar2.getClass();
                Logger logger2 = ja.a.f17872f;
                try {
                    fa.m b9 = aVar2.f17875c.b(sVar.b());
                    if (b9 == null) {
                        String format = String.format("Transport backend '%s' is not registered", sVar.b());
                        logger2.warning(format);
                        jVar.a(new IllegalArgumentException(format));
                    } else {
                        aVar2.f17877e.M(new i2.b0(2, aVar2, sVar, b9.b(nVar)));
                        jVar.a(null);
                    }
                    return;
                } catch (Exception e10) {
                    logger2.warning("Error scheduling event " + e10.getMessage());
                    jVar.a(e10);
                    return;
                }
            default:
                ze.l lVar2 = (ze.l) obj4;
                String str2 = (String) obj3;
                Map<String, String> map = (Map) obj2;
                List<ze.j> list2 = (List) obj;
                String reference = lVar2.f38362g.getReference();
                ze.g gVar = lVar2.f38356a;
                if (reference != null) {
                    gVar.i(str2, lVar2.f38362g.getReference());
                }
                if (!map.isEmpty()) {
                    gVar.g(str2, map, false);
                }
                if (!list2.isEmpty()) {
                    gVar.h(str2, list2);
                    return;
                }
                return;
        }
    }
}
