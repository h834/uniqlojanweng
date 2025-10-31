package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class y implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28277b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28278c;

    public /* synthetic */ y(t0 t0Var, boolean z10, int i10) {
        this.f28276a = i10;
        this.f28277b = t0Var;
        this.f28278c = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28276a;
        boolean z10 = this.f28278c;
        t0 this$0 = this.f28277b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.A0(z10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.y0(z10);
                return;
        }
    }
}
