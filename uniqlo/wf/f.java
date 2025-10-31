package wf;

import android.app.Application;
import java.util.Collections;
import java.util.Map;
import l2.m;
import uf.j;
import uf.k;
import uf.n;
import xf.h;
import xf.i;

/* compiled from: DaggerUniversalComponent.java */
/* loaded from: classes2.dex */
public final class f implements g {

    /* renamed from: a, reason: collision with root package name */
    public wr.a<Application> f34222a;

    /* renamed from: b, reason: collision with root package name */
    public wr.a<j> f34223b = tf.a.a(k.a.f32525a);

    /* renamed from: c, reason: collision with root package name */
    public wr.a<uf.a> f34224c;

    /* renamed from: d, reason: collision with root package name */
    public h f34225d;

    /* renamed from: e, reason: collision with root package name */
    public xf.e f34226e;

    /* renamed from: f, reason: collision with root package name */
    public xf.f f34227f;

    /* renamed from: g, reason: collision with root package name */
    public xf.g f34228g;
    public xf.g h;

    /* renamed from: i, reason: collision with root package name */
    public h f34229i;

    /* renamed from: j, reason: collision with root package name */
    public xf.f f34230j;

    /* renamed from: k, reason: collision with root package name */
    public xf.e f34231k;

    public f(xf.a aVar, xf.d dVar) {
        this.f34222a = tf.a.a(new xf.b(aVar, 0));
        this.f34224c = tf.a.a(new uf.b(this.f34222a, 0));
        i iVar = new i(dVar, this.f34222a);
        this.f34225d = new h(dVar, iVar, 1);
        this.f34226e = new xf.e(dVar, iVar, 1);
        this.f34227f = new xf.f(dVar, iVar, 1);
        this.f34228g = new xf.g(dVar, iVar, 1);
        this.h = new xf.g(dVar, iVar, 0);
        this.f34229i = new h(dVar, iVar, 0);
        this.f34230j = new xf.f(dVar, iVar, 0);
        this.f34231k = new xf.e(dVar, iVar, 0);
    }

    @Override // wf.g
    public final j a() {
        return this.f34223b.get();
    }

    @Override // wf.g
    public final Application b() {
        return this.f34222a.get();
    }

    @Override // wf.g
    public final Map<String, wr.a<n>> c() {
        m mVar = new m();
        mVar.m("IMAGE_ONLY_PORTRAIT", this.f34225d);
        mVar.m("IMAGE_ONLY_LANDSCAPE", this.f34226e);
        mVar.m("MODAL_LANDSCAPE", this.f34227f);
        mVar.m("MODAL_PORTRAIT", this.f34228g);
        mVar.m("CARD_LANDSCAPE", this.h);
        mVar.m("CARD_PORTRAIT", this.f34229i);
        mVar.m("BANNER_PORTRAIT", this.f34230j);
        mVar.m("BANNER_LANDSCAPE", this.f34231k);
        Map map = (Map) mVar.f22135a;
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(map);
    }

    @Override // wf.g
    public final uf.a d() {
        return this.f34224c.get();
    }
}
