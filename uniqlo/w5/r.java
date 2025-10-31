package w5;

import b6.q;
import java.util.ArrayList;
import java.util.List;
import x5.a;

/* compiled from: TrimPathContent.java */
/* loaded from: classes.dex */
public final class r implements b, a.InterfaceC0510a {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f34055a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f34056b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final q.a f34057c;

    /* renamed from: d, reason: collision with root package name */
    public final x5.c f34058d;

    /* renamed from: e, reason: collision with root package name */
    public final x5.c f34059e;

    /* renamed from: f, reason: collision with root package name */
    public final x5.c f34060f;

    public r(c6.b bVar, b6.q qVar) {
        qVar.getClass();
        this.f34055a = qVar.f6661e;
        this.f34057c = qVar.f6657a;
        x5.a<Float, Float> b9 = qVar.f6658b.b();
        this.f34058d = (x5.c) b9;
        x5.a<Float, Float> b10 = qVar.f6659c.b();
        this.f34059e = (x5.c) b10;
        x5.a<Float, Float> b11 = qVar.f6660d.b();
        this.f34060f = (x5.c) b11;
        bVar.e(b9);
        bVar.e(b10);
        bVar.e(b11);
        b9.a(this);
        b10.a(this);
        b11.a(this);
    }

    @Override // x5.a.InterfaceC0510a
    public final void a() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f34056b;
            if (i10 < arrayList.size()) {
                ((a.InterfaceC0510a) arrayList.get(i10)).a();
                i10++;
            } else {
                return;
            }
        }
    }

    public final void c(a.InterfaceC0510a interfaceC0510a) {
        this.f34056b.add(interfaceC0510a);
    }

    @Override // w5.b
    public final void b(List<b> list, List<b> list2) {
    }
}
