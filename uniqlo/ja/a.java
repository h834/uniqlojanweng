package ja;

import ba.j;
import ea.h;
import ea.w;
import h2.v0;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import ka.l;

/* compiled from: DefaultScheduler.java */
/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f17872f = Logger.getLogger(w.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final l f17873a;

    /* renamed from: b, reason: collision with root package name */
    public final Executor f17874b;

    /* renamed from: c, reason: collision with root package name */
    public final fa.e f17875c;

    /* renamed from: d, reason: collision with root package name */
    public final la.d f17876d;

    /* renamed from: e, reason: collision with root package name */
    public final ma.a f17877e;

    public a(Executor executor, fa.e eVar, l lVar, la.d dVar, ma.a aVar) {
        this.f17874b = executor;
        this.f17875c = eVar;
        this.f17873a = lVar;
        this.f17876d = dVar;
        this.f17877e = aVar;
    }

    @Override // ja.c
    public final void a(j jVar, h hVar, ea.j jVar2) {
        this.f17874b.execute(new v0(this, jVar2, jVar, hVar, 2));
    }
}
