package ap;

import bo.a;
import kotlin.jvm.internal.Intrinsics;
import um.z;

/* compiled from: StoreSelectionFragment.kt */
/* loaded from: classes2.dex */
public final class h implements a.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f6202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gp.l f6203b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j f6204c;

    public h(g gVar, gp.l lVar, j jVar) {
        this.f6202a = gVar;
        this.f6203b = lVar;
        this.f6204c = jVar;
    }

    @Override // bo.a.b
    public final void onDismiss() {
        g gVar = this.f6202a;
        if (lj.o.e(gVar)) {
            this.f6203b.y(this.f6204c);
            z zVar = gVar.f6173o0;
            if (zVar != null) {
                zVar.H.s(true);
            } else {
                Intrinsics.k("storeSelectionViewModel");
                throw null;
            }
        }
    }

    @Override // bo.a.b
    public final void a() {
    }

    @Override // bo.a.b
    public final void b() {
    }
}
