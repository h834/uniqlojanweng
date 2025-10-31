package ng;

import og.a;

/* compiled from: FirebasePerformanceInitializer.java */
/* loaded from: classes2.dex */
public final class d implements a.InterfaceC0343a {

    /* renamed from: a, reason: collision with root package name */
    public static final rg.a f24422a = rg.a.d();

    @Override // og.a.InterfaceC0343a
    public final void a() {
        try {
            rg.a aVar = c.f24417e;
        } catch (IllegalStateException e10) {
            f24422a.g("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e10);
        }
    }
}
