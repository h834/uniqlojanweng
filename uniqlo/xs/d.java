package xs;

import kotlin.Unit;
import ws.l;
import ws.m;

/* compiled from: Runnable.kt */
/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f36388a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f36389b;

    public d(m mVar, f fVar) {
        this.f36388a = mVar;
        this.f36389b = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f36388a.n(this.f36389b, Unit.f21786a);
    }
}
