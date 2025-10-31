package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class c0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28186b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28187c;

    public /* synthetic */ c0(t0 t0Var, boolean z10, int i10) {
        this.f28185a = i10;
        this.f28186b = t0Var;
        this.f28187c = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28185a;
        boolean z10 = this.f28187c;
        t0 this$0 = this.f28186b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.z0(z10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.D0(z10);
                return;
        }
    }
}
