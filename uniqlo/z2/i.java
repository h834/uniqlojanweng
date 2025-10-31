package z2;

import android.view.Surface;
import d2.y;
import z2.l;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l.a f37945a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f37946b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37947c;

    public /* synthetic */ i(l.a aVar, Surface surface, long j10) {
        this.f37945a = aVar;
        this.f37946b = surface;
        this.f37947c = j10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a aVar = this.f37945a;
        aVar.getClass();
        int i10 = y.f11361a;
        aVar.f37956b.r(this.f37947c, this.f37946b);
    }
}
