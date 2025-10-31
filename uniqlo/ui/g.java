package ui;

import java.util.ArrayList;
import yb.q3;

/* compiled from: Decoder.java */
/* loaded from: classes2.dex */
public class g implements sh.n {

    /* renamed from: a, reason: collision with root package name */
    public final sh.j f32605a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f32606b = new ArrayList();

    public g(sh.g gVar) {
        this.f32605a = gVar;
    }

    @Override // sh.n
    public final void a(sh.m mVar) {
        this.f32606b.add(mVar);
    }

    public q3 b(sh.i iVar) {
        return new q3(new zh.f(iVar));
    }
}
