package h2;

import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import h2.a1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15456a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t2.j f15457b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t2.k f15458c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15460e;

    public /* synthetic */ y0(Object obj, Object obj2, t2.j jVar, t2.k kVar, int i10) {
        this.f15456a = i10;
        this.f15459d = obj;
        this.f15460e = obj2;
        this.f15457b = jVar;
        this.f15458c = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15456a;
        t2.k kVar = this.f15458c;
        t2.j jVar = this.f15457b;
        Object obj = this.f15460e;
        Object obj2 = this.f15459d;
        switch (i10) {
            case 0:
                Pair pair = (Pair) obj;
                ((a1.a) obj2).f15126b.h.f0(((Integer) pair.first).intValue(), (i.b) pair.second, jVar, kVar);
                return;
            default:
                j.a aVar = (j.a) obj2;
                ((androidx.media3.exoplayer.source.j) obj).N(aVar.f5058a, aVar.f5059b, jVar, kVar);
                return;
        }
    }
}
