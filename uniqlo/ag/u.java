package ag;

import android.app.Application;

/* compiled from: ImpressionStorageClient_Factory.java */
/* loaded from: classes2.dex */
public final class u implements rf.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f960a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f961b;

    public /* synthetic */ u(wr.a aVar, int i10) {
        this.f960a = i10;
        this.f961b = aVar;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f960a;
        wr.a aVar = this.f961b;
        switch (i10) {
            case 0:
                return new t((j0) aVar.get());
            default:
                return new k0((Application) aVar.get());
        }
    }
}
