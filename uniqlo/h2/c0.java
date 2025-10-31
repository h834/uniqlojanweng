package h2;

import androidx.media3.common.p;
import d2.j;
import ma.a;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c0 implements j.a, a.InterfaceC0310a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15164b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15165c;

    public /* synthetic */ c0(int i10, p.d dVar, p.d dVar2) {
        this.f15163a = i10;
        this.f15164b = dVar;
        this.f15165c = dVar2;
    }

    @Override // ma.a.InterfaceC0310a
    public final Object execute() {
        ka.h hVar = (ka.h) this.f15164b;
        hVar.f20770d.b((ea.s) this.f15165c, this.f15163a + 1);
        return null;
    }

    @Override // d2.j.a
    public final void invoke(Object obj) {
        p.d dVar = (p.d) this.f15164b;
        p.d dVar2 = (p.d) this.f15165c;
        p.c cVar = (p.c) obj;
        cVar.d0();
        cVar.y(this.f15163a, dVar, dVar2);
    }

    public /* synthetic */ c0(ka.h hVar, ea.s sVar, int i10) {
        this.f15164b = hVar;
        this.f15165c = sVar;
        this.f15163a = i10;
    }
}
