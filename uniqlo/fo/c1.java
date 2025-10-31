package fo;

import com.queue_it.androidsdk.QueueITException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import w7.d0;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class c1 extends androidx.datastore.preferences.protobuf.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f14038b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w7.a0 f14039c;

    public c1(t0 t0Var, w7.a0 a0Var) {
        this.f14038b = t0Var;
        this.f14039c = a0Var;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void B(n2.p pVar) {
        Map<String, w7.a0> map = t8.e.f31547a;
        t8.e.f31548b = (String) pVar.f23956a;
        wl.i1 i1Var = this.f14038b.A0;
        if (i1Var != null) {
            d0.a aVar = new d0.a(this.f14039c);
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            i1Var.S4 = aVar;
            return;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void D() {
        wl.i1 i1Var = this.f14038b.A0;
        if (i1Var != null) {
            d0.b bVar = new d0.b(this.f14039c);
            Intrinsics.checkNotNullParameter(bVar, "<set-?>");
            i1Var.S4 = bVar;
            return;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void H(zi.m mVar) {
        vt.a.f33658a.a("onSessionRestart", new Object[0]);
        if (mVar != null) {
            try {
                this.f14038b.f0();
                mVar.a();
            } catch (QueueITException e10) {
                vt.a.f33658a.d(e10, a0.a.k("error: ", e10.getMessage()), new Object[0]);
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void X() {
        vt.a.f33658a.a("onWebViewClosed", new Object[0]);
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void h(zi.a aVar, String str) {
        vt.a.f33658a.b(a0.a.k("Critical error: ", str), new Object[0]);
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void s(lh.d dVar) {
        vt.a.f33658a.a("onQueueDisabled", new Object[0]);
        Map<String, w7.a0> map = t8.e.f31547a;
        t8.e.f31548b = dVar.f22458a;
        t0 t0Var = this.f14038b;
        wl.i1 i1Var = t0Var.A0;
        if (i1Var != null) {
            d0.a aVar = new d0.a(this.f14039c);
            Intrinsics.checkNotNullParameter(aVar, "<set-?>");
            i1Var.S4 = aVar;
            t0Var.K0();
            return;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // androidx.datastore.preferences.protobuf.f
    public final void u() {
        vt.a.f33658a.a("onQueueItUnavailable", new Object[0]);
    }
}
