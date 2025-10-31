package q8;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes.dex */
public final /* synthetic */ class a0 implements yq.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f28176b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f28177c;

    public /* synthetic */ a0(t0 t0Var, boolean z10, int i10) {
        this.f28175a = i10;
        this.f28176b = t0Var;
        this.f28177c = z10;
    }

    @Override // yq.a
    public final void run() {
        int i10 = this.f28175a;
        boolean z10 = this.f28177c;
        t0 this$0 = this.f28176b;
        switch (i10) {
            case 0:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28269c.c(Boolean.valueOf(z10));
                return;
            case 1:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.s(z10);
                return;
            default:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f28267a.L(z10);
                return;
        }
    }
}
