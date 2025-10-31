package h2;

import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import h2.a1;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class w0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15441a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t2.k f15442b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15443c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15445e;

    public /* synthetic */ w0(Object obj, Object obj2, Object obj3, t2.k kVar, int i10) {
        this.f15441a = i10;
        this.f15443c = obj;
        this.f15444d = obj2;
        this.f15445e = obj3;
        this.f15442b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15441a;
        t2.k kVar = this.f15442b;
        Object obj = this.f15445e;
        Object obj2 = this.f15444d;
        Object obj3 = this.f15443c;
        switch (i10) {
            case 0:
                Pair pair = (Pair) obj2;
                ((a1.a) obj3).f15126b.h.N(((Integer) pair.first).intValue(), (i.b) pair.second, (t2.j) obj, kVar);
                return;
            default:
                ((androidx.media3.exoplayer.source.j) obj2).Q(((j.a) obj3).f5058a, (i.b) obj, kVar);
                return;
        }
    }
}
